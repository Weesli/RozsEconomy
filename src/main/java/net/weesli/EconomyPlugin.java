package net.weesli;

import com.dunystudios.hytale.plugins.IEcoAPI;
import com.hypixel.hytale.common.plugin.PluginManifest;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import net.weesli.impl.Economy;
import net.weesli.storage.DatabaseSource;

import javax.annotation.Nonnull;
import java.sql.SQLException;

public class EconomyPlugin extends JavaPlugin {

    private static EconomyPlugin instance;
    public static final PluginManifest MANIFEST = PluginManifest.corePlugin(EconomyPlugin.class).build();
    private ConfigManager configManager;
    private DatabaseSource databaseSource;
    private IEcoAPI economy;

    public EconomyPlugin(@Nonnull JavaPluginInit init) {
        super(init);
        instance = this;
    }

    @Override
    protected void setup() {
        configManager = new ConfigManager();
        try {
            databaseSource = new DatabaseSource();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        IEcoAPI.Service.setInstance(new Economy());
        economy = IEcoAPI.Service.getInstance();
        getCommandRegistry().registerCommand(new EconomyCommand());
    }

    public static EconomyPlugin getInstance() {
        return instance;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public DatabaseSource getDatabaseSource() {
        return databaseSource;
    }

    public IEcoAPI getEconomy() {
        return economy;
    }
}