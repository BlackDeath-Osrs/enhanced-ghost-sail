package com.ghostsail;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup(GhostSailConfig.GROUP)
public interface GhostSailConfig extends Config
{
    String GROUP = "enhancedghostsail";

    @ConfigItem(
        keyName = "barrowsColour",
        name = "Barrows colour",
        description = "Tints the sail and its glow the ghostly purple-pink of the Barrows brothers",
        position = 0
    )
    default boolean barrowsColour()
    {
        return false;
    }
}
