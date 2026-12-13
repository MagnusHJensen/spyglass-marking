package dk.magnusjensen.spyglassmarking.platform;

import dk.magnusjensen.spyglassmarking.network.MarkPayload;
import dk.magnusjensen.spyglassmarking.platform.services.INetworkHelper;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;

public class FabricNetworkHelper implements INetworkHelper {

    @Override
    public boolean canReceiveMarks(ServerPlayer player) {
        return ServerPlayNetworking.canSend(player, MarkPayload.TYPE);
    }

    @Override
    public void sendMark(ServerPlayer player, MarkPayload payload) {
        ServerPlayNetworking.send(player, payload);
    }
}
