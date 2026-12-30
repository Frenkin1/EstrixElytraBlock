package dev.estrixElytraBlock.service;

import dev.estrixElytraBlock.config.ConfigManager;
import net.kyori.adventure.text.Component;
import org.bukkit.World;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class FlyChecker {

    private final ConfigManager config;
    private final Map<UUID, Long> cooldowns = new ConcurrentHashMap<>();

    public FlyChecker(ConfigManager config) {
        this.config = config;
    }

    public boolean shouldBlockFlight(Player player) {
        if (player.hasPermission("rainelytra.bypass")) {
            return false;
        }

        World world = player.getWorld();
        if (config.isWorldDisabled(world.getName()) || !world.hasStorm()) {
            return false;
        }

        boolean isThunder = world.isThundering();
        if (isThunder && !config.isBlockOnThunder()) {
            return false;
        }
        if (!isThunder && !config.isBlockOnRain()) {
            return false;
        }

        if (config.isIgnoreDryBiomes()) {
            double humidity = player.getLocation().getBlock().getHumidity();
            if (humidity <= 0.0) {
                return false;
            }
        }

        return true;
    }

    public void sendWarning(Player player) {
        Component message = config.getFlightBlockedMessage();
        if (message.equals(Component.empty())) {
            return;
        }

        long now = System.currentTimeMillis();
        UUID uuid = player.getUniqueId();
        long lastSent = cooldowns.getOrDefault(uuid, 0L);

        if (now - lastSent >= config.getMessageCooldownMs()) {
            if (config.isUseActionBar()) {
                player.sendActionBar(message);
            } else {
                player.sendMessage(message);
            }
            cooldowns.put(uuid, now);
        }
    }

    public void clearCooldown(UUID uuid) {
        cooldowns.remove(uuid);
    }
}
