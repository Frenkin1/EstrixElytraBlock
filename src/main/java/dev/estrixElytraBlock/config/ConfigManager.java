package dev.estrixElytraBlock.config;

import dev.estrixElytraBlock.EstrixElytraBlock;
import dev.estrixElytraBlock.utils.ColorUtils;
import net.kyori.adventure.text.Component;
import org.checkerframework.checker.units.qual.C;

import java.util.HashSet;
import java.util.Set;

public final class ConfigManager {

    private final EstrixElytraBlock plugin;

    private boolean blockOnRain;
    private boolean blockOnThunder;
    private boolean ignoreDryBiomes;
    private boolean useActionBar;
    private long messageCooldownMs;
    private Set<String> disabledWorlds;

    private Component flyBlockedMessage;
    private Component reloadedMessage;
    private Component noPermissionMessage;
    private Component usageMessage;

    public ConfigManager(EstrixElytraBlock plugin) {
        this.plugin = plugin;
        plugin.saveDefaultConfig();
        reload();
    }

    public void reload() {
        plugin.reloadConfig();
        var config = plugin.getConfig();
        this.blockOnRain = config.getBoolean("settings.block-on-rain", true);
        this.blockOnThunder = config.getBoolean("settings.block-on-thunder", true);
        this.ignoreDryBiomes = config.getBoolean("settings.ignore-dry-biomes", true);
        this.useActionBar = config.getBoolean("settings.use-actionbar", true);
        this.messageCooldownMs = config.getLong("settings.message-cooldown-ms", 1500L);
        this.disabledWorlds = new HashSet<>(config.getStringList("settings.disabled-worlds"));

        this.flyBlockedMessage = ColorUtils.colorize(config.getString("messages.flight-blocked"));
        this.reloadedMessage = ColorUtils.colorize(config.getString("messages.reloaded"));
        this.noPermissionMessage = ColorUtils.colorize(config.getString("messages.no-permission"));
        this.usageMessage = ColorUtils.colorize(config.getString("messages.usage", "&cИспользование: /rainelytra reload"));
    }

    public boolean isBlockOnRain() { return blockOnRain; }
    public boolean isBlockOnThunder() { return blockOnThunder; }
    public boolean isIgnoreDryBiomes() { return ignoreDryBiomes; }
    public boolean isUseActionBar() { return useActionBar; }
    public long getMessageCooldownMs() { return messageCooldownMs; }
    public boolean isWorldDisabled(String worldName) { return disabledWorlds.contains(worldName); }

    public Component getFlightBlockedMessage() { return flyBlockedMessage; }
    public Component getReloadedMessage() { return reloadedMessage; }
    public Component getNoPermissionMessage() { return noPermissionMessage; }
    public Component getUsageMessage() { return usageMessage; }
}