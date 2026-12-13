package dk.magnusjensen.spyglassmarking;

import dk.magnusjensen.spyglassmarking.client.SpyglassMarkingClient;
import dk.magnusjensen.spyglassmarking.network.MarkPayload;
import dk.magnusjensen.spyglassmarking.network.MarkRequestPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = Constants.MOD_ID, dist = Dist.CLIENT)
public class NeoForgeSpyglassMarkingClient {

    public NeoForgeSpyglassMarkingClient() {
        SpyglassMarkingClient.init(new SpyglassMarkingClient.Sender() {
            @Override
            public boolean canSend() {
                ClientPacketListener connection = Minecraft.getInstance().getConnection();
                return connection != null && connection.hasChannel(MarkRequestPayload.TYPE);
            }

            @Override
            public void send(MarkRequestPayload payload) {
                ClientPacketDistributor.sendToServer(payload);
            }
        });
        NeoForge.EVENT_BUS.addListener((ClientTickEvent.Pre event) -> SpyglassMarkingClient.onClientTickStart(Minecraft.getInstance()));
    }

    // Only ever called on the client, so the client class is never loaded on a dedicated server.
    static void onMark(MarkPayload payload) {
        SpyglassMarkingClient.onMark(payload);
    }
}
