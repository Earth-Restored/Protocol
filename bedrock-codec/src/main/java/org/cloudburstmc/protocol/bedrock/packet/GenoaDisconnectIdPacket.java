package org.cloudburstmc.protocol.bedrock.packet;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.cloudburstmc.protocol.bedrock.data.GenoaBlockDropReward;
import org.cloudburstmc.protocol.bedrock.data.GenoaRewardSummaryItem;
import org.cloudburstmc.protocol.bedrock.data.GenoaRewardedItem;
import org.cloudburstmc.protocol.common.PacketSignal;

import java.util.List;
import java.util.UUID;

@Data
@EqualsAndHashCode(doNotUseGetters = true)
@ToString(doNotUseGetters = true)
public class GenoaDisconnectIdPacket implements BedrockPacket {
    private long buildplatesStreamVersion;
    private long challengesStreamVersion;
    private long profilesStreamVersion;
    private long craftingStreamVersion;
    private long inventoryStreamVersion;
    private long smeltingStreamVersion;
    private long tokensStreamVersion;

    private List<GenoaRewardSummaryItem> rewardSummary = new ObjectArrayList<>();
    /**
     * Map-serialized list of mobs killed (UUID -> count) displayed on the AR end screen.
     */
    private List<GenoaRewardedItem> rewardedItems = new ObjectArrayList<>();

    /**
     * Total XP earned from mobs killed, displayed in {@code adventure.mobs_killed.title}.
     */
    private long mobsKilledXp;
    private List<UUID> rewardedTokens = new ObjectArrayList<>();
    private List<String> brokenBlocks = new ObjectArrayList<>();
    /**
     * Bonus XP earned from active boosts, displayed in {@code adventure.boosts_used.title}.
     */
    private long boostBonusXp;
    /**
     * Adventure chest item drop rewards displayed in {@code #adventure_chest_collection}.
     */
    private List<GenoaBlockDropReward> blockDropRewards = new ObjectArrayList<>();
    /**
     * Adventure chest rarity ({@code 0} = Common, {@code 1} = Uncommon, {@code 2} = Rare,
     * {@code 3} = Epic, {@code 4} = Legendary, {@code 5} = OOBE, {@code 6} = None).
     */
    private int adventureChestRarity;
    private boolean hasDied;

    @Override
    public final PacketSignal handle(BedrockPacketHandler handler) {
        return handler.handle(this);
    }

    public BedrockPacketType getPacketType() {
        return BedrockPacketType.GENOA_DISCONNECT_ID;
    }
}
