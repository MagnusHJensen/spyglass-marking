package dk.magnusjensen.spyglassmarking.client;

import dk.magnusjensen.spyglassmarking.network.MarkPayload;
import dk.magnusjensen.spyglassmarking.network.MarkRequestPayload;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

/**
 * Client side: turns a left-click while zoomed into a mark request, and keeps track of what is glowing.
 */
public final class SpyglassMarkingClient {
    /** Further than any server will accept; the server decides the real limit. */
    private static final double REACH = 512;

    private static final Int2ObjectMap<Mark> MARKS = new Int2ObjectOpenHashMap<>();
    private static @Nullable Sender sender;
    private static @Nullable ClientLevel marksLevel;

    private SpyglassMarkingClient() {
    }

    public static void init(Sender networkSender) {
        sender = networkSender;
    }

    /**
     * Call at the start of every client tick, before vanilla handles key presses. While an item is in use vanilla
     * throws attack clicks away, so they are taken here first.
     */
    public static void onClientTickStart(Minecraft minecraft) {
        LocalPlayer player = minecraft.player;
        if (minecraft.level != marksLevel) {
            MARKS.clear();
            marksLevel = minecraft.level;
        }
        if (player == null || minecraft.level == null) {
            return;
        }

        long now = minecraft.level.getGameTime();
        MARKS.values().removeIf(mark -> mark.expiresAt() <= now);

        if (!player.isScoping() || minecraft.gui.screen() != null) {
            return;
        }
        boolean clicked = false;
        while (minecraft.options.keyAttack.consumeClick()) {
            clicked = true;
        }
        if (clicked && sender != null && sender.canSend()) {
            Entity target = findTarget(player);
            if (target != null) {
                sender.send(new MarkRequestPayload(target.getId()));
            }
        }
    }

    public static void onMark(MarkPayload payload) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null) {
            return;
        }
        MARKS.put(payload.entityId(), new Mark(minecraft.level.getGameTime() + payload.durationTicks(), payload.color()));
        minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.NOTE_BLOCK_BELL.value(), 1.5F, 0.6F));
    }

    public static boolean isMarked(Entity entity) {
        return !MARKS.isEmpty() && entity.level() == marksLevel && MARKS.containsKey(entity.getId());
    }

    public static int markColor(Entity entity) {
        Mark mark = MARKS.get(entity.getId());
        return mark == null ? 0xFFFFFF : mark.color();
    }

    private static @Nullable Entity findTarget(LocalPlayer player) {
        Vec3 eye = player.getEyePosition();
        Vec3 look = player.getViewVector(1.0F);
        Vec3 end = eye.add(look.scale(REACH));
        // Stop at the first block, so nothing behind a wall gets picked.
        end = player.level().clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player)).getLocation();
        AABB searchBox = player.getBoundingBox().expandTowards(end.subtract(eye)).inflate(1.0);
        EntityHitResult hit = ProjectileUtil.getEntityHitResult(player, eye, end, searchBox,
            entity -> entity instanceof LivingEntity && !entity.isSpectator() && entity.isPickable(), eye.distanceToSqr(end));
        return hit == null ? null : hit.getEntity();
    }

    private record Mark(long expiresAt, int color) {
    }

    /** Sends mark requests to the server, implemented per loader. */
    public interface Sender {
        /** Whether the server we're connected to has the mod. */
        boolean canSend();

        void send(MarkRequestPayload payload);
    }
}
