package org.cloudburstmc.protocol.bedrock.codec.v425_genoa.serializer;

import io.netty.buffer.ByteBuf;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodecHelper;
import org.cloudburstmc.protocol.bedrock.codec.BedrockPacketSerializer;
import org.cloudburstmc.protocol.bedrock.packet.GenoaPlayerHurtPacket;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class GenoaPlayerHurtSerializer_v425_Genoa implements BedrockPacketSerializer<GenoaPlayerHurtPacket> {
    public static final GenoaPlayerHurtSerializer_v425_Genoa INSTANCE = new GenoaPlayerHurtSerializer_v425_Genoa();

    @Override
    public void serialize(ByteBuf buffer, BedrockCodecHelper helper, GenoaPlayerHurtPacket packet) {
        buffer.writeIntLE(packet.getDamagingEntityType());
        buffer.writeIntLE(packet.getDamageCause());
        buffer.writeFloatLE(packet.getDamage());
        helper.writeVector3f(buffer, packet.getAttackerPosition());
    }

    @Override
    public void deserialize(ByteBuf buffer, BedrockCodecHelper helper, GenoaPlayerHurtPacket packet) {
        packet.setDamagingEntityType(buffer.readIntLE());
        packet.setDamageCause(buffer.readIntLE());
        packet.setDamage(buffer.readFloatLE());
        packet.setAttackerPosition(helper.readVector3f(buffer));
    }
}
