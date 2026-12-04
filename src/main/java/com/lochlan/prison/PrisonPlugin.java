package com.lochlan.prison;

import com.lochlan.prison.command.PrisonCommand;
import com.lochlan.prison.listener.CuffListener;
import com.lochlan.prison.listener.GuardListener;
import com.lochlan.prison.listener.LockdownListener;
import com.lochlan.prison.listener.TaserListener;
import com.lochlan.prison.manager.PrisonManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class PrisonPlugin extends JavaPlugin {

    private static PrisonPlugin instance;
    private PrisonManager prisonManager;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        this.prisonManager = new PrisonManager(this);
        this.prisonManager.load();

        getCommand("prison").setExecutor(new PrisonCommand(this));
        getCommand("prison").setTabCompleter(new PrisonCommand(this));

        getServer().getPluginManager().registerEvents(new TaserListener(this), this);
        getServer().getPluginManager().registerEvents(new CuffListener(this), this);
        getServer().getPluginManager().registerEvents(new LockdownListener(this), this);
        getServer().getPluginManager().registerEvents(new GuardListener(this), this);

        getLogger().info("PrisonSystem enabled – /prison build | guard | tools | lockdown");
    }

    @Override
    public void onDisable() {
        if (prisonManager != null) {
            prisonManager.save();
        }
        getLogger().info("PrisonSystem disabled");
    }

    public static PrisonPlugin getInstance() {
        return instance;
    }

    public PrisonManager getPrisonManager() {
        return prisonManager;
    }
}
