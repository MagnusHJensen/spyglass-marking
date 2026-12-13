package dk.magnusjensen.spyglassmarking.platform.services;

import dk.magnusjensen.spyglassmarking.network.MarkPayload;
import net.minecraft.server.level.ServerPlayer;

// Server side only. Client side sending is set up by each loader's client entrypoint, so a dedicated server
// never loads client classes.
public interface INetworkHelper {

    boolean canReceiveMarks(ServerPlayer player);

    void sendMark(ServerPlayer player, MarkPayload payload);
}
