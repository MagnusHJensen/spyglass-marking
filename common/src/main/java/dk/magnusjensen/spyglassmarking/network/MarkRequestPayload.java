package dk.magnusjensen.spyglassmarking.network;

import dk.magnusjensen.spyglassmarking.Constants;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/**
 * Client to server: "I left-clicked this entity while looking through a spyglass".
 */
public record MarkRequestPayload(int entityId) implements CustomPacketPayload {
    public static final Type<MarkRequestPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "mark_request"));
    public static final StreamCodec<ByteBuf, MarkRequestPayload> CODEC = ByteBufCodecs.VAR_INT.map(MarkRequestPayload::new, MarkRequestPayload::entityId);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
