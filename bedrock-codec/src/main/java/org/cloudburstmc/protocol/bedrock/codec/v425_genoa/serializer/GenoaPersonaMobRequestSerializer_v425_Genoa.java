package org.cloudburstmc.protocol.bedrock.codec.v425_genoa.serializer;

import io.netty.buffer.ByteBuf;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodecHelper;
import org.cloudburstmc.protocol.bedrock.codec.BedrockPacketSerializer;
import org.cloudburstmc.protocol.bedrock.packet.GenoaPersonaMobRequestPacket;
import org.cloudburstmc.protocol.common.util.VarInts;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class GenoaPersonaMobRequestSerializer_v425_Genoa implements BedrockPacketSerializer<GenoaPersonaMobRequestPacket> {
    public static final GenoaPersonaMobRequestSerializer_v425_Genoa INSTANCE = new GenoaPersonaMobRequestSerializer_v425_Genoa();

    @Override
    public void serialize(ByteBuf buffer, BedrockCodecHelper helper, GenoaPersonaMobRequestPacket packet) {
        VarInts.writeUnsignedLong(buffer, packet.getUniqueEntityId());
        helper.writeString(buffer, packet.getSkinId());
        helper.writeString(buffer, packet.getSkinData());
    }

    @Override
    public void deserialize(ByteBuf buffer, BedrockCodecHelper helper, GenoaPersonaMobRequestPacket packet) {
        packet.setUniqueEntityId(VarInts.readUnsignedLong(buffer));
        packet.setSkinId(helper.readString(buffer));
        packet.setSkinData(helper.readString(buffer));
    }
}
