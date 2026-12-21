package org.cloudburstmc.protocol.bedrock.data;

import lombok.Value;

@Value
public class GenoaNetworkOwnershipStatus {
    byte ownershipStatus;
    long runtimeEntityId;
}
