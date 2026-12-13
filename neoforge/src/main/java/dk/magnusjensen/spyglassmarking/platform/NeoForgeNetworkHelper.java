package dk.magnusjensen.spyglassmarking.platform;

import dk.magnusjensen.spyglassmarking.network.MarkPayload;
import dk.magnusjensen.spyglassmarking.platform.services.INetworkHelper;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;

public class NeoForgeNetworkHelper implements INetworkHelper {

    @Override
    public boolean canReceiveMarks(ServerPlayer player) {
        return player.connection.hasChannel(MarkPayload.TYPE);
    }

    @Override
    public void sendMark(ServerPlayer player, MarkPayload payload) {
        PacketDistributor.sendToPlayer(player, payload);
    }
}
