package dk.magnusjensen.spyglassmarking;

import dk.magnusjensen.spyglassmarking.config.SpyglassMarkingConfig;
import dk.magnusjensen.spyglassmarking.network.MarkRequestPayload;
import fuzs.forgeconfigapiport.api.config.v2.ForgeConfigRegistry;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraftforge.fml.config.ModConfig;

public class FabricSpyglassMarking implements ModInitializer {

    @Override
    public void onInitialize() {
        ForgeConfigRegistry.INSTANCE.register(Constants.MOD_ID, ModConfig.Type.COMMON, SpyglassMarkingConfig.SPEC);

        ServerPlayNetworking.registerGlobalReceiver(MarkRequestPayload.ID, (server, player, handler, buf, responseSender) -> {
            MarkRequestPayload payload = MarkRequestPayload.read(buf);
            server.execute(() -> SpyglassMarking.onMarkRequest(player, payload));
        });
    }
}
