package org.cloudburstmc.protocol.bedrock.codec.v425_genoa.serializer;

import io.netty.buffer.ByteBuf;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodecHelper;
import org.cloudburstmc.protocol.bedrock.codec.BedrockPacketSerializer;
import org.cloudburstmc.protocol.bedrock.packet.GenoaGuestPlayerJoinRequestPacket;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class GenoaGuestPlayerJoinRequestSerializer_v425_Genoa implements BedrockPacketSerializer<GenoaGuestPlayerJoinRequestPacket> {
    public static final GenoaGuestPlayerJoinRequestSerializer_v425_Genoa INSTANCE = new GenoaGuestPlayerJoinRequestSerializer_v425_Genoa();

    @Override
    public void serialize(ByteBuf buffer, BedrockCodecHelper helper, GenoaGuestPlayerJoinRequestPacket packet) {
        helper.writeString(buffer, packet.getGuestPlayerId());
        buffer.writeBoolean(packet.isHasGuestName());
        if (packet.isHasGuestName()) {
            helper.writeString(buffer, packet.getGuestName());
        }
    }

    @Override
    public void deserialize(ByteBuf buffer, BedrockCodecHelper helper, GenoaGuestPlayerJoinRequestPacket packet) {
        packet.setGuestPlayerId(helper.readString(buffer));
        packet.setHasGuestName(buffer.readBoolean());
        if (packet.isHasGuestName()) {
            packet.setGuestName(helper.readString(buffer));
        }
    }
}
