package dk.magnusjensen.spyglassmarking;

import dk.magnusjensen.spyglassmarking.client.SpyglassMarkingClient;
import dk.magnusjensen.spyglassmarking.network.MarkPayload;
import dk.magnusjensen.spyglassmarking.network.MarkRequestPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class FabricSpyglassMarkingClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        SpyglassMarkingClient.init(new SpyglassMarkingClient.Sender() {
            @Override
            public boolean canSend() {
                return ClientPlayNetworking.canSend(MarkRequestPayload.TYPE);
            }

            @Override
            public void send(MarkRequestPayload payload) {
                ClientPlayNetworking.send(payload);
            }
        });
        ClientTickEvents.START_CLIENT_TICK.register(SpyglassMarkingClient::onClientTickStart);
        ClientPlayNetworking.registerGlobalReceiver(MarkPayload.TYPE, (payload, context) -> SpyglassMarkingClient.onMark(payload));
    }
}
