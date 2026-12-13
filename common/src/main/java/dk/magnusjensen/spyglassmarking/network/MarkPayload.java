package dk.magnusjensen.spyglassmarking.network;

import dk.magnusjensen.spyglassmarking.Constants;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/**
 * Server to client: make this entity glow in this color for this many ticks.
 */
public record MarkPayload(int entityId, int durationTicks, int color) implements CustomPacketPayload {
    public static final Type<MarkPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "mark"));
    public static final StreamCodec<ByteBuf, MarkPayload> CODEC = StreamCodec.composite(
        ByteBufCodecs.VAR_INT, MarkPayload::entityId,
        ByteBufCodecs.VAR_INT, MarkPayload::durationTicks,
        ByteBufCodecs.INT, MarkPayload::color,
        MarkPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
