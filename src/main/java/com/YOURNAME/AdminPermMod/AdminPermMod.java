package com.YOURNAME.AdminPermMod;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.YOURNAME.AdminPermMod.Commands.FlyCommand;
import com.YOURNAME.AdminPermMod.Storage.FlyStorage;

import javax.annotation.Nonnull;
import java.util.logging.Level;

/**
 * AdminPermMod - Permission-based admin commands for Hytale
 */
public class AdminPermMod extends JavaPlugin {

    private static AdminPermMod instance;

    public AdminPermMod(@Nonnull JavaPluginInit init) {
        super(init);
        instance = this;
    }

    @Override
    protected void setup() {
        getLogger().at(Level.INFO).log("AdminPermMod is setting up...");

        // Register commands
        getCommandRegistry().registerCommand(new FlyCommand());

        getLogger().at(Level.INFO).log("AdminPermMod setup complete!");
    }

    @Override
    protected void start() {
        getLogger().at(Level.INFO).log("AdminPermMod has started!");
    }

    @Override
    protected void shutdown() {
        getLogger().at(Level.INFO).log("AdminPermMod is shutting down...");
        FlyStorage.clearAll();
    }

    public static AdminPermMod getInstance() {
        return instance;
    }
}
