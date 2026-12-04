package com.lochlan.prison.listener;

import com.lochlan.prison.PrisonPlugin;
import org.bukkit.event.Listener;

/**
 * Placeholder for future guard-specific events (e.g. armor, special interactions).
 * Currently all logic lives in the other listeners + command.
 */
public class GuardListener implements Listener {

    private final PrisonPlugin plugin;

    public GuardListener(PrisonPlugin plugin) {
        this.plugin = plugin;
    }
}
