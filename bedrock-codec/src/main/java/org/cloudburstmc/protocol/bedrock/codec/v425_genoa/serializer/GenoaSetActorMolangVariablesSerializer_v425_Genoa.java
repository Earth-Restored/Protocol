package org.cloudburstmc.protocol.bedrock.codec.v425_genoa.serializer;

import io.netty.buffer.ByteBuf;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodecHelper;
import org.cloudburstmc.protocol.bedrock.codec.BedrockPacketSerializer;
import org.cloudburstmc.protocol.bedrock.data.GenoaMolangVariable;
import org.cloudburstmc.protocol.bedrock.packet.GenoaSetActorMolangVariablesPacket;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class GenoaSetActorMolangVariablesSerializer_v425_Genoa implements BedrockPacketSerializer<GenoaSetActorMolangVariablesPacket> {
    public static final GenoaSetActorMolangVariablesSerializer_v425_Genoa INSTANCE = new GenoaSetActorMolangVariablesSerializer_v425_Genoa();

    @Override
    public void serialize(ByteBuf buffer, BedrockCodecHelper helper, GenoaSetActorMolangVariablesPacket packet) {
        buffer.writeLongLE(packet.getUniqueEntityId());
        helper.writeArray(buffer, packet.getVariables(), (buf, codecHelper, variable) -> {
            codecHelper.writeString(buf, variable.getName());
            buf.writeFloatLE(variable.getValue());
        });
    }

    @Override
    public void deserialize(ByteBuf buffer, BedrockCodecHelper helper, GenoaSetActorMolangVariablesPacket packet) {
        packet.setUniqueEntityId(buffer.readLongLE());
        helper.readArray(buffer, packet.getVariables(), (buf, codecHelper) -> {
            String name = codecHelper.readString(buf);
            float value = buf.readFloatLE();
            return new GenoaMolangVariable(name, value);
        });
    }
}
