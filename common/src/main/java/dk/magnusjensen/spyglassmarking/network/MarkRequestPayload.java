package dk.magnusjensen.spyglassmarking.network;

import dk.magnusjensen.spyglassmarking.Constants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

/**
 * Client to server: "I left-clicked this entity while looking through a spyglass".
 */
public record MarkRequestPayload(int entityId) {
    public static final ResourceLocation ID = new ResourceLocation(Constants.MOD_ID, "mark_request");

    public void write(FriendlyByteBuf buf) {
        buf.writeVarInt(entityId);
    }

    public static MarkRequestPayload read(FriendlyByteBuf buf) {
        return new MarkRequestPayload(buf.readVarInt());
    }
}
