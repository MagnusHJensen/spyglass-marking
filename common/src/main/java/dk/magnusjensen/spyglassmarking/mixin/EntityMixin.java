package dk.magnusjensen.spyglassmarking.mixin;

import dk.magnusjensen.spyglassmarking.client.SpyglassMarkingClient;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityMixin {

    // The glow outline takes its color from the team color.
    @Inject(method = "getTeamColor", at = @At("HEAD"), cancellable = true)
    private void spyglassmarking$markColor(CallbackInfoReturnable<Integer> cir) {
        Entity self = (Entity) (Object) this;
        if (SpyglassMarkingClient.isMarked(self)) {
            cir.setReturnValue(SpyglassMarkingClient.markColor(self));
        }
    }
}
