package dk.magnusjensen.spyglassmarking;

import dk.magnusjensen.spyglassmarking.client.SpyglassMarkingClient;
import dk.magnusjensen.spyglassmarking.network.MarkPayload;
import dk.magnusjensen.spyglassmarking.network.MarkRequestPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.network.FriendlyByteBuf;

public class FabricSpyglassMarkingClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        SpyglassMarkingClient.init(new SpyglassMarkingClient.Sender() {
            @Override
            public boolean canSend() {
                return ClientPlayNetworking.canSend(MarkRequestPayload.ID);
            }

            @Override
            public void send(MarkRequestPayload payload) {
                FriendlyByteBuf buf = PacketByteBufs.create();
                payload.write(buf);
                ClientPlayNetworking.send(MarkRequestPayload.ID, buf);
            }
        });
        ClientTickEvents.START_CLIENT_TICK.register(SpyglassMarkingClient::onClientTickStart);
        ClientPlayNetworking.registerGlobalReceiver(MarkPayload.ID, (client, handler, buf, responseSender) -> {
            MarkPayload payload = MarkPayload.read(buf);
            client.execute(() -> SpyglassMarkingClient.onMark(payload));
        });
    }
}
