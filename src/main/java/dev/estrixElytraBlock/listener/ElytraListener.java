package dev.estrixElytraBlock.listener;

import dev.estrixElytraBlock.service.FlyChecker;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityToggleGlideEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.weather.WeatherChangeEvent;

public final class ElytraListener implements Listener {

    private final FlyChecker flightService;

    public ElytraListener(FlyChecker flightService) {
        this.flightService = flightService;
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onGlideToggle(EntityToggleGlideEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!event.isGliding()) return;

        if (flightService.shouldBlockFlight(player)) {
            event.setCancelled(true);
            flightService.sendWarning(player);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerMove(PlayerMoveEvent event) {
        if (!event.hasChangedBlock()) return;

        Player player = event.getPlayer();
        if (player.isGliding() && flightService.shouldBlockFlight(player)) {
            player.setGliding(false);
            flightService.sendWarning(player);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onWeatherChange(WeatherChangeEvent event) {
        if (!event.toWeatherState()) return;

        for (Player player : event.getWorld().getPlayers()) {
            if (player.isGliding() && flightService.shouldBlockFlight(player)) {
                player.setGliding(false);
                flightService.sendWarning(player);
            }
        }
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        flightService.clearCooldown(event.getPlayer().getUniqueId());
    }
}
