package dk.magnusjensen.spyglassmarking;

import dk.magnusjensen.spyglassmarking.client.SpyglassMarkingClient;
import dk.magnusjensen.spyglassmarking.network.MarkPayload;
import dk.magnusjensen.spyglassmarking.network.MarkRequestPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;

public final class ForgeSpyglassMarkingClient {

    private ForgeSpyglassMarkingClient() {
    }

    static void init() {
        SpyglassMarkingClient.init(new SpyglassMarkingClient.Sender() {
            @Override
            public boolean canSend() {
                ClientPacketListener connection = Minecraft.getInstance().getConnection();
                return connection != null && ForgeSpyglassMarking.CHANNEL.isRemotePresent(connection.getConnection());
            }

            @Override
            public void send(MarkRequestPayload payload) {
                ForgeSpyglassMarking.CHANNEL.sendToServer(payload);
            }
        });
        MinecraftForge.EVENT_BUS.addListener((TickEvent.ClientTickEvent event) -> {
            if (event.phase == TickEvent.Phase.START) {
                SpyglassMarkingClient.onClientTickStart(Minecraft.getInstance());
            }
        });
    }

    static void onMark(MarkPayload payload) {
        SpyglassMarkingClient.onMark(payload);
    }
}
