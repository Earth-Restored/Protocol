package org.cloudburstmc.protocol.bedrock.codec.v425_genoa.serializer;

import io.netty.buffer.ByteBuf;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodecHelper;
import org.cloudburstmc.protocol.bedrock.codec.BedrockPacketSerializer;
import org.cloudburstmc.protocol.bedrock.packet.GenoaBannerMessagePacket;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class GenoaBannerMessageSerializer_v425_Genoa implements BedrockPacketSerializer<GenoaBannerMessagePacket> {
    public static final GenoaBannerMessageSerializer_v425_Genoa INSTANCE = new GenoaBannerMessageSerializer_v425_Genoa();

    @Override
    public void serialize(ByteBuf buffer, BedrockCodecHelper helper, GenoaBannerMessagePacket packet) {
        helper.writeString(buffer, packet.getMessage());
        helper.writeArray(buffer, packet.getParameters(), helper::writeString);
        helper.writeArray(buffer, packet.getUiStates(), ByteBuf::writeIntLE);
        buffer.writeIntLE(packet.getBannerType());
        buffer.writeIntLE(packet.getBannerPriority());
        buffer.writeIntLE(packet.getBannerStyle());
        buffer.writeFloatLE(packet.getDuration());
    }

    @Override
    public void deserialize(ByteBuf buffer, BedrockCodecHelper helper, GenoaBannerMessagePacket packet) {
        packet.setMessage(helper.readString(buffer));
        helper.readArray(buffer, packet.getParameters(), helper::readString);
        helper.readArray(buffer, packet.getUiStates(), ByteBuf::readIntLE);
        packet.setBannerType(buffer.readIntLE());
        packet.setBannerPriority(buffer.readIntLE());
        packet.setBannerStyle(buffer.readIntLE());
        packet.setDuration(buffer.readFloatLE());
    }
}
