package dk.magnusjensen.spyglassmarking;

import dk.magnusjensen.spyglassmarking.config.SpyglassMarkingConfig;
import dk.magnusjensen.spyglassmarking.network.MarkPayload;
import dk.magnusjensen.spyglassmarking.network.MarkRequestPayload;
import fuzs.forgeconfigapiport.fabric.api.v5.ConfigRegistry;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.neoforged.fml.config.ModConfig;

public class FabricSpyglassMarking implements ModInitializer {

    @Override
    public void onInitialize() {
        ConfigRegistry.INSTANCE.register(Constants.MOD_ID, ModConfig.Type.COMMON, SpyglassMarkingConfig.SPEC);

        PayloadTypeRegistry.serverboundPlay().register(MarkRequestPayload.TYPE, MarkRequestPayload.CODEC);
        PayloadTypeRegistry.clientboundPlay().register(MarkPayload.TYPE, MarkPayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(MarkRequestPayload.TYPE,
            (payload, context) -> SpyglassMarking.onMarkRequest(context.player(), payload));
    }
}
