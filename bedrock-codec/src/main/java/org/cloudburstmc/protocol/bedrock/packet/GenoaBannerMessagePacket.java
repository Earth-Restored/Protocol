package org.cloudburstmc.protocol.bedrock.packet;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.cloudburstmc.protocol.common.PacketSignal;

import java.util.List;

@Data
@EqualsAndHashCode(doNotUseGetters = true)
@ToString(doNotUseGetters = true)
public class GenoaBannerMessagePacket implements BedrockPacket {
    private String message;
    private final List<String> parameters = new ObjectArrayList<>();
    private final List<Integer> uiStates = new ObjectArrayList<>();
    private int bannerType;
    private int bannerPriority;
    private int bannerStyle;
    private float duration;

    @Override
    public final PacketSignal handle(BedrockPacketHandler handler) {
        return handler.handle(this);
    }

    @Override
    public BedrockPacketType getPacketType() {
        return BedrockPacketType.GENOA_BANNER_MESSAGE;
    }
}
