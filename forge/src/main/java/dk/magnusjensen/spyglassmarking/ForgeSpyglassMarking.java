package dk.magnusjensen.spyglassmarking;

import dk.magnusjensen.spyglassmarking.config.SpyglassMarkingConfig;
import dk.magnusjensen.spyglassmarking.network.MarkPayload;
import dk.magnusjensen.spyglassmarking.network.MarkRequestPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.Optional;
import java.util.function.Supplier;

@Mod(Constants.MOD_ID)
public class ForgeSpyglassMarking {
    private static final String PROTOCOL = "1";
    // Accepting a missing channel lets players without the mod join.
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
        new ResourceLocation(Constants.MOD_ID, "main"),
        () -> PROTOCOL,
        NetworkRegistry.acceptMissingOr(PROTOCOL),
        NetworkRegistry.acceptMissingOr(PROTOCOL)
    );

    public ForgeSpyglassMarking() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, SpyglassMarkingConfig.SPEC);

        CHANNEL.registerMessage(0, MarkRequestPayload.class, MarkRequestPayload::write, MarkRequestPayload::read,
            ForgeSpyglassMarking::handleMarkRequest, Optional.of(NetworkDirection.PLAY_TO_SERVER));
        CHANNEL.registerMessage(1, MarkPayload.class, MarkPayload::write, MarkPayload::read,
            ForgeSpyglassMarking::handleMark, Optional.of(NetworkDirection.PLAY_TO_CLIENT));

        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> ForgeSpyglassMarkingClient::init);
    }

    private static void handleMarkRequest(MarkRequestPayload payload, Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() -> {
            if (context.get().getSender() != null) {
                SpyglassMarking.onMarkRequest(context.get().getSender(), payload);
            }
        });
        context.get().setPacketHandled(true);
    }

    private static void handleMark(MarkPayload payload, Supplier<NetworkEvent.Context> context) {
        // Only ever runs on the client, so the client class is never loaded on a dedicated server.
        context.get().enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ForgeSpyglassMarkingClient.onMark(payload)));
        context.get().setPacketHandled(true);
    }
}
