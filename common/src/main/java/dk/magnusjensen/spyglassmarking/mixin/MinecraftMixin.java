package dk.magnusjensen.spyglassmarking.mixin;

import dk.magnusjensen.spyglassmarking.client.SpyglassMarkingClient;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public class MinecraftMixin {

    // Marked entities get the outline only on this client, the server's glowing flag is never touched.
    @Inject(method = "shouldEntityAppearGlowing", at = @At("HEAD"), cancellable = true)
    private void spyglassmarking$glowWhenMarked(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (SpyglassMarkingClient.isMarked(entity)) {
            cir.setReturnValue(true);
        }
    }
}
