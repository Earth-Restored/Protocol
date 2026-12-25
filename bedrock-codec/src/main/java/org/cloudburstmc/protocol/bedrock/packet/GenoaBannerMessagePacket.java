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
    /**
     * Localization key or raw text message to display in the banner.
     */
    private String message;

    /**
     * Optional formatting parameters substituted into {@link #message} during localization.
     */
    private final List<String> parameters = new ObjectArrayList<>();

    /**
     * Optional set of Genoa UI state IDs in which this banner is allowed to display.
     * When empty, the banner is not restricted to specific UI states.
     */
    private final List<Integer> uiStates = new ObjectArrayList<>();

    /**
     * Banner category / type:
     * <ul>
     *     <li>{@code 1} - Warning / AR alert</li>
     *     <li>{@code 2} - Notice</li>
     *     <li>{@code 3} - Toast</li>
     *     <li>{@code 4} - Code scan status</li>
     *     <li>{@code 5} - Server / multiplayer banner</li>
     * </ul>
     */
    private int bannerType;

    /**
     * Display priority when multiple banners are queued:
     * <ul>
     *     <li>{@code 1} - Low / standard</li>
     *     <li>{@code 2} - Medium</li>
     *     <li>{@code 3} - High</li>
     *     <li>{@code 4} - Critical</li>
     * </ul>
     */
    private int bannerPriority;

    /**
     * Visual presentation style:
     * <ul>
     *     <li>{@code 0} - Default / standard banner style</li>
     *     <li>{@code 1..4} - Specialized styles used by specific client banners (e.g. find-anchor, empty bucket, code scan)</li>
     * </ul>
     */
    private int bannerStyle;

    /**
     * Duration in seconds to keep the banner visible on screen (e.g. {@code 5.0f}).
     */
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
