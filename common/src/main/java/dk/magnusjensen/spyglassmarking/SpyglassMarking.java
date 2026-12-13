package dk.magnusjensen.spyglassmarking;

import dk.magnusjensen.spyglassmarking.config.SpyglassMarkingConfig;
import dk.magnusjensen.spyglassmarking.network.MarkPayload;
import dk.magnusjensen.spyglassmarking.network.MarkRequestPayload;
import dk.magnusjensen.spyglassmarking.platform.Services;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.Map;
import java.util.WeakHashMap;

public final class SpyglassMarking {
    // Weak keys, so players who leave don't stay in the map.
    private static final Map<ServerPlayer, Long> LAST_MARK = new WeakHashMap<>();

    private SpyglassMarking() {
    }

    public static void onMarkRequest(ServerPlayer marker, MarkRequestPayload request) {
        // The client only sends while zoomed in, but don't trust it.
        if (!marker.isScoping() || marker.isSpectator()) {
            return;
        }

        ServerLevel level = marker.serverLevel();
        Entity target = level.getEntity(request.entityId());
        if (!canBeMarked(marker, target) || !tryUseCooldown(marker)) {
            return;
        }

        SpyglassMarkingConfig config = SpyglassMarkingConfig.CONFIG;
        MarkPayload mark = new MarkPayload(target.getId(), config.glowSeconds.get() * 20, config.glowColorRgb());
        for (ServerPlayer viewer : level.players()) {
            if (canSee(viewer, marker, config) && Services.NETWORK.canReceiveMarks(viewer)) {
                Services.NETWORK.sendMark(viewer, mark);
            }
        }
    }

    private static boolean tryUseCooldown(ServerPlayer marker) {
        long now = marker.level().getGameTime();
        long cooldownTicks = Math.round(SpyglassMarkingConfig.CONFIG.cooldownSeconds.get() * 20);
        Long last = LAST_MARK.get(marker);
        if (last != null && now - last < cooldownTicks) {
            return false;
        }
        LAST_MARK.put(marker, now);
        return true;
    }

    private static boolean canBeMarked(ServerPlayer marker, Entity target) {
        if (!(target instanceof LivingEntity) || target instanceof ArmorStand || target == marker
            || !target.isAlive() || target.isSpectator() || target.isInvisible()) {
            return false;
        }

        int maxDistance = SpyglassMarkingConfig.CONFIG.maxDistance.get();
        if (marker.distanceToSqr(target) > (double) maxDistance * maxDistance) {
            return false;
        }

        // No marking through walls, but a target half behind a block still counts.
        Vec3 eye = marker.getEyePosition();
        for (Vec3 point : new Vec3[]{target.getEyePosition(), target.getBoundingBox().getCenter(), target.position()}) {
            if (marker.level().clip(new ClipContext(eye, point, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, marker)).getType() == HitResult.Type.MISS) {
                return true;
            }
        }
        return false;
    }

    private static boolean canSee(ServerPlayer viewer, ServerPlayer marker, SpyglassMarkingConfig config) {
        return viewer == marker
            || config.visibleTo.get() == SpyglassMarkingConfig.Visibility.ALL
            || viewer.isAlliedTo(marker);
    }
}
