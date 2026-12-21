package org.cloudburstmc.protocol.bedrock.codec.v425_genoa.serializer;

import io.netty.buffer.ByteBuf;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodecHelper;
import org.cloudburstmc.protocol.bedrock.codec.BedrockPacketSerializer;
import org.cloudburstmc.protocol.bedrock.data.GenoaItemAwardedNotification;
import org.cloudburstmc.protocol.bedrock.packet.GenoaItemAwardedNotificationPacket;

import java.util.UUID;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class GenoaItemAwardedNotificationSerializer_v425_Genoa implements BedrockPacketSerializer<GenoaItemAwardedNotificationPacket> {
    public static final GenoaItemAwardedNotificationSerializer_v425_Genoa INSTANCE = new GenoaItemAwardedNotificationSerializer_v425_Genoa();

    @Override
    public void serialize(ByteBuf buffer, BedrockCodecHelper helper, GenoaItemAwardedNotificationPacket packet) {
        helper.writeString(buffer, packet.getTitle());
        helper.writeString(buffer, packet.getIconPath());
        helper.writeString(buffer, packet.getSoundEvent());
        helper.writeArray(buffer, packet.getRewards(), ByteBuf::writeIntLE, (buf, codecHelper, reward) -> {
            buf.writeIntLE((int) reward.getRewardType());
            buf.writeIntLE(reward.getAmount());
            codecHelper.writeUuid(buf, reward.getCatalogItemUuid());
        });
    }

    @Override
    public void deserialize(ByteBuf buffer, BedrockCodecHelper helper, GenoaItemAwardedNotificationPacket packet) {
        packet.setTitle(helper.readString(buffer));
        packet.setIconPath(helper.readString(buffer));
        packet.setSoundEvent(helper.readString(buffer));
        helper.readArray(buffer, packet.getRewards(), ByteBuf::readUnsignedIntLE, (buf, codecHelper) -> {
            long rewardType = buf.readUnsignedIntLE();
            int amount = buf.readIntLE();
            UUID uuid = codecHelper.readUuid(buf);
            return new GenoaItemAwardedNotification(rewardType, amount, uuid);
        });
    }
}
