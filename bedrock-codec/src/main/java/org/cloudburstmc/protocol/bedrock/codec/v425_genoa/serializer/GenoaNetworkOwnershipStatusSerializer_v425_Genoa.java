package org.cloudburstmc.protocol.bedrock.codec.v425_genoa.serializer;

import io.netty.buffer.ByteBuf;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodecHelper;
import org.cloudburstmc.protocol.bedrock.codec.BedrockPacketSerializer;
import org.cloudburstmc.protocol.bedrock.data.GenoaNetworkOwnershipStatus;
import org.cloudburstmc.protocol.bedrock.packet.GenoaNetworkOwnershipStatusPacket;
import org.cloudburstmc.protocol.common.util.VarInts;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class GenoaNetworkOwnershipStatusSerializer_v425_Genoa implements BedrockPacketSerializer<GenoaNetworkOwnershipStatusPacket> {
    public static final GenoaNetworkOwnershipStatusSerializer_v425_Genoa INSTANCE = new GenoaNetworkOwnershipStatusSerializer_v425_Genoa();

    @Override
    public void serialize(ByteBuf buffer, BedrockCodecHelper helper, GenoaNetworkOwnershipStatusPacket packet) {
        helper.writeArray(buffer, packet.getStatuses(), ByteBuf::writeLongLE, (buf, codecHelper, status) -> {
            buf.writeByte(status.getOwnershipStatus());
            VarInts.writeUnsignedLong(buf, status.getRuntimeEntityId());
        });
    }

    @Override
    public void deserialize(ByteBuf buffer, BedrockCodecHelper helper, GenoaNetworkOwnershipStatusPacket packet) {
        helper.readArray(buffer, packet.getStatuses(), ByteBuf::readLongLE, (buf, codecHelper) -> {
            byte ownershipStatus = buf.readByte();
            long runtimeEntityId = VarInts.readUnsignedLong(buf);
            return new GenoaNetworkOwnershipStatus(ownershipStatus, runtimeEntityId);
        });
    }
}
