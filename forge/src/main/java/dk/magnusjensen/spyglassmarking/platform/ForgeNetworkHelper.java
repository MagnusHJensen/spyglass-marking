package dk.magnusjensen.spyglassmarking.platform;

import dk.magnusjensen.spyglassmarking.ForgeSpyglassMarking;
import dk.magnusjensen.spyglassmarking.network.MarkPayload;
import dk.magnusjensen.spyglassmarking.platform.services.INetworkHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.PacketDistributor;

public class ForgeNetworkHelper implements INetworkHelper {

    @Override
    public boolean canReceiveMarks(ServerPlayer player) {
        return ForgeSpyglassMarking.CHANNEL.isRemotePresent(player.connection.connection);
    }

    @Override
    public void sendMark(ServerPlayer player, MarkPayload payload) {
        ForgeSpyglassMarking.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), payload);
    }
}
