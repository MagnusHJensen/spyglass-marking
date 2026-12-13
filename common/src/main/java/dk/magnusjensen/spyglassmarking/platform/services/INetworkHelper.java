package dk.magnusjensen.spyglassmarking.platform.services;

import dk.magnusjensen.spyglassmarking.network.MarkPayload;
import net.minecraft.server.level.ServerPlayer;

/**
 * Server side networking. Client side sending lives in {@code SpyglassMarkingClient.Sender}, set up by the loader's
 * client entrypoint, so a dedicated server never loads client classes.
 */
public interface INetworkHelper {

    /** Whether this player's client has the mod, and so can show marks. */
    boolean canReceiveMarks(ServerPlayer player);

    void sendMark(ServerPlayer player, MarkPayload payload);
}
