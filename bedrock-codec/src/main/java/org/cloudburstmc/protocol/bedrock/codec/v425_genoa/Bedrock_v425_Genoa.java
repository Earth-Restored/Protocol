package org.cloudburstmc.protocol.bedrock.codec.v425_genoa;

import org.cloudburstmc.protocol.bedrock.codec.BedrockCodec;
import org.cloudburstmc.protocol.bedrock.codec.EntityDataTypeMap;
import org.cloudburstmc.protocol.bedrock.codec.v340.serializer.VideoStreamConnectSerializer_v340;
import org.cloudburstmc.protocol.bedrock.codec.v354.serializer.LecternUpdateSerializer_v354;
import org.cloudburstmc.protocol.bedrock.codec.v354.serializer.MapCreateLockedCopySerializer_v354;
import org.cloudburstmc.protocol.bedrock.codec.v354.serializer.OnScreenTextureAnimationSerializer_v354;
import org.cloudburstmc.protocol.bedrock.codec.v361.Bedrock_v361;
import org.cloudburstmc.protocol.bedrock.codec.v425_genoa.serializer.*;
import org.cloudburstmc.protocol.bedrock.data.PacketRecipient;
import org.cloudburstmc.protocol.bedrock.data.entity.EntityDataFormat;
import org.cloudburstmc.protocol.bedrock.data.entity.EntityDataTypes;
import org.cloudburstmc.protocol.bedrock.packet.*;

public class Bedrock_v425_Genoa extends Bedrock_v361 {
    protected static final EntityDataTypeMap ENTITY_DATA = Bedrock_v361.ENTITY_DATA.toBuilder()
            .insert(EntityDataTypes.GENOA_ENTITY_DATA, 82, EntityDataFormat.BYTE)
            .insert(EntityDataTypes.GENOA_OWNER_PLAYFAB_ID, 104, EntityDataFormat.STRING)
            .insert(EntityDataTypes.GENOA_PERSONA_APPEARANCE, 105, EntityDataFormat.STRING)
            .build();

    public static final BedrockCodec CODEC = Bedrock_v361.CODEC.toBuilder()
            .protocolVersion(5000425)
            .minecraftVersion("0.33.0")
            .helper(() -> new BedrockCodecHelper_v425_Genoa(ENTITY_DATA, GAME_RULE_TYPES))
            .updateSerializer(StartGamePacket.class, StartGameSerializer_v425_Genoa.INSTANCE)
            .updateSerializer(InventoryTransactionPacket.class, InventoryTransactionSerializer_v425_Genoa.INSTANCE)
            .updateSerializer(LevelChunkPacket.class, LevelChunkSerializer_v425_Genoa.INSTANCE)
            .updateSerializer(PlayerListPacket.class, PlayerListSerializer_v425_Genoa.INSTANCE)
            .deregisterPacket(LevelEventGenericPacket.class)
            .deregisterPacket(LecternUpdatePacket.class)
            .deregisterPacket(VideoStreamConnectPacket.class)
            .deregisterPacket(OnScreenTextureAnimationPacket.class)
            .deregisterPacket(MapCreateLockedCopyPacket.class)
            .deregisterPacket(ClientCacheStatusPacket.class)
            .deregisterPacket(StructureTemplateDataRequestPacket.class)
            .deregisterPacket(StructureTemplateDataResponsePacket.class)
            .deregisterPacket(UpdateBlockPropertiesPacket.class)
            .deregisterPacket(ClientCacheBlobStatusPacket.class)
            .deregisterPacket(ClientCacheMissResponsePacket.class)
            .registerPacket(LecternUpdatePacket::new, LecternUpdateSerializer_v354.INSTANCE, 124, PacketRecipient.SERVER)
            .registerPacket(VideoStreamConnectPacket::new, VideoStreamConnectSerializer_v340.INSTANCE, 125, PacketRecipient.CLIENT)
            .registerPacket(MapCreateLockedCopyPacket::new, MapCreateLockedCopySerializer_v354.INSTANCE, 126, PacketRecipient.SERVER)
            .registerPacket(OnScreenTextureAnimationPacket::new, OnScreenTextureAnimationSerializer_v354.INSTANCE, 127, PacketRecipient.CLIENT)
            .registerPacket(GenoaInventoryDataPacket::new, GenoaInventoryDataSerializer_v425_Genoa.INSTANCE, 128, PacketRecipient.BOTH)
            .registerPacket(GenoaOpenInventoryPacket::new, GenoaOpenInventorySerializer_v425_Genoa.INSTANCE, 129, PacketRecipient.SERVER)
            .registerPacket(GenoaItemPickupPacket::new, GenoaItemPickupSerializer_v425_Genoa.INSTANCE, 130, PacketRecipient.SERVER)
            .registerPacket(GenoaShareAnchorPacket::new, GenoaShareAnchorSerializer_v425_Genoa.INSTANCE, 131, PacketRecipient.BOTH)
            .registerPacket(GenoaWorldManipulationPacket::new, GenoaWorldManipulationSerializer_v425_Genoa.INSTANCE, 132, PacketRecipient.BOTH)
            .registerPacket(GenoaDisconnectIdPacket::new, GenoaDisconnectIdSerializer_v425_Genoa.INSTANCE, 134, PacketRecipient.CLIENT)
            .registerPacket(GenoaItemParticlePacket::new, GenoaItemParticleSerializer_v425_Genoa.INSTANCE, 135, PacketRecipient.CLIENT)
            .registerPacket(GenoaThirdPersonItemParticlePacket::new, GenoaThirdPersonItemParticleSerializer_v425_Genoa.INSTANCE, 136, PacketRecipient.BOTH)
            .registerPacket(GenoaNetworkTransformPacket::new, GenoaNetworkTransformSerializer_v425_Genoa.INSTANCE, 137, PacketRecipient.BOTH)
            .registerPacket(GenoaUpdateBlockPacket::new, GenoaUpdateBlockSerializer_v425_Genoa.INSTANCE, 138, PacketRecipient.CLIENT)
            .registerPacket(GenoaPersonaMobRequestPacket::new, GenoaPersonaMobRequestSerializer_v425_Genoa.INSTANCE, 139, PacketRecipient.SERVER)
            .registerPacket(GenoaBannerMessagePacket::new, GenoaBannerMessageSerializer_v425_Genoa.INSTANCE, 140, PacketRecipient.CLIENT)
            .registerPacket(GenoaBlockDestroyPacket::new, GenoaBlockDestroySerializer_v425_Genoa.INSTANCE, 141, PacketRecipient.CLIENT)
            .registerPacket(GenoaNetworkOwnershipRequestPacket::new, GenoaNetworkOwnershipRequestSerializer_v425_Genoa.INSTANCE, 142, PacketRecipient.SERVER)
            .registerPacket(GenoaNetworkOwnershipStatusPacket::new, GenoaNetworkOwnershipStatusSerializer_v425_Genoa.INSTANCE, 143, PacketRecipient.BOTH)
            .registerPacket(GenoaPlayerHurtPacket::new, GenoaPlayerHurtSerializer_v425_Genoa.INSTANCE, 144, PacketRecipient.CLIENT)
            .registerPacket(GenoaSetActorMolangVariablesPacket::new, GenoaSetActorMolangVariablesSerializer_v425_Genoa.INSTANCE, 145, PacketRecipient.CLIENT)
            .registerPacket(GenoaDisconnectRequestPacket::new, GenoaDisconnectRequestSerializer_v425_Genoa.INSTANCE, 146, PacketRecipient.SERVER)
            .registerPacket(GenoaDisconnectStartPacket::new, GenoaDisconnectStartSerializer_v425_Genoa.INSTANCE, 147, PacketRecipient.CLIENT)
            .registerPacket(GenoaGameplaySettingsPacket::new, GenoaGameplaySettingsSerializer_v425_Genoa.INSTANCE, 148, PacketRecipient.CLIENT)
            .registerPacket(GenoaBlockHitNoDamagePacket::new, GenoaBlockHitNoDamageSerializer_v425_Genoa.INSTANCE, 149, PacketRecipient.CLIENT)
            .registerPacket(GenoaItemBrokeNotificationPacket::new, GenoaItemBrokeNotificationSerializer_v425_Genoa.INSTANCE, 150, PacketRecipient.CLIENT)
            .registerPacket(GenoaGuestPlayerJoinRequestPacket::new, GenoaGuestPlayerJoinRequestSerializer_v425_Genoa.INSTANCE, 151, PacketRecipient.CLIENT)
            .registerPacket(GenoaGuestPlayerJoinResponsePacket::new, GenoaGuestPlayerJoinResponseSerializer_v425_Genoa.INSTANCE, 152, PacketRecipient.SERVER)
            .registerPacket(GenoaItemAwardedNotificationPacket::new, GenoaItemAwardedNotificationSerializer_v425_Genoa.INSTANCE, 153, PacketRecipient.CLIENT)
            .registerPacket(GenoaEventFlatbufferPacket::new, GenoaEventFlatbufferSerializer_v425_Genoa.INSTANCE, 154, PacketRecipient.CLIENT)
            .build();
}
