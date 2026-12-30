package dev.estrixElytraBlock;

import dev.estrixElytraBlock.commands.ReloadCommand;
import dev.estrixElytraBlock.config.ConfigManager;
import dev.estrixElytraBlock.listener.ElytraListener;
import dev.estrixElytraBlock.service.FlyChecker;
import org.bukkit.plugin.java.JavaPlugin;

public final class EstrixElytraBlock extends  JavaPlugin {

    private ConfigManager configManager;
    private FlyChecker flyChecker;

    @Override
    public void onEnable() {
        this.configManager = new ConfigManager(this);
        this.flyChecker = new FlyChecker(configManager);

        getServer().getPluginManager().registerEvents(new ElytraListener(flyChecker), this);

        var command = getCommand("EstrixElytrablock");
        if (command != null) {
            var ReloadCommand = new ReloadCommand(configManager);
            command.setExecutor(ReloadCommand);
            command.setTabCompleter(ReloadCommand);
        }

        getLogger().info("EstrixElytraBlock был включён");

    }

        public ConfigManager getConfigManager() {
            return configManager;
        }

        public FlyChecker getFlyChecker() {
            return flyChecker;
    }

    @Override
    public void onDisable() {
        getLogger().info("EstrixElytraBlock был выключен!");
    }
}