package dk.magnusjensen.spyglassmarking.network;

import dk.magnusjensen.spyglassmarking.Constants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

/**
 * Server to client: make this entity glow in this color for this many ticks.
 */
public record MarkPayload(int entityId, int durationTicks, int color) {
    public static final ResourceLocation ID = new ResourceLocation(Constants.MOD_ID, "mark");

    public void write(FriendlyByteBuf buf) {
        buf.writeVarInt(entityId);
        buf.writeVarInt(durationTicks);
        buf.writeInt(color);
    }

    public static MarkPayload read(FriendlyByteBuf buf) {
        return new MarkPayload(buf.readVarInt(), buf.readVarInt(), buf.readInt());
    }
}
