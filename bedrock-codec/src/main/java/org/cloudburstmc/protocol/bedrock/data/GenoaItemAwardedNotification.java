package org.cloudburstmc.protocol.bedrock.data;

import lombok.Value;

import java.util.UUID;

@Value
public class GenoaItemAwardedNotification {
    /**
     * The type of reward (matches {@link GenoaRewardSummaryItem#getRewardType()}, e.g. {@code 2} for item rewards).
     */
    long rewardType;
    int amount;
    UUID catalogItemUuid;
}
