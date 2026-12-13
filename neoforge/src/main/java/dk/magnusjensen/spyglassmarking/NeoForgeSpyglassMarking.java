package dk.magnusjensen.spyglassmarking;

import dk.magnusjensen.spyglassmarking.config.SpyglassMarkingConfig;
import dk.magnusjensen.spyglassmarking.network.MarkPayload;
import dk.magnusjensen.spyglassmarking.network.MarkRequestPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@Mod(Constants.MOD_ID)
public class NeoForgeSpyglassMarking {

    public NeoForgeSpyglassMarking(IEventBus modBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, SpyglassMarkingConfig.SPEC);
        modBus.addListener(NeoForgeSpyglassMarking::registerPayloads);
    }

    private static void registerPayloads(RegisterPayloadHandlersEvent event) {
        // Optional, so players without the mod can still join.
        PayloadRegistrar registrar = event.registrar("1").optional();
        registrar.playToServer(MarkRequestPayload.TYPE, MarkRequestPayload.CODEC, (payload, context) -> {
            if (context.player() instanceof ServerPlayer player) {
                SpyglassMarking.onMarkRequest(player, payload);
            }
        });
        registrar.playToClient(MarkPayload.TYPE, MarkPayload.CODEC, (payload, context) -> NeoForgeSpyglassMarkingClient.onMark(payload));
    }
}
