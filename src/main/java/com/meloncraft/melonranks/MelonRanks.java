
package com.meloncraft.melonranks;

import org.bukkit.plugin.java.JavaPlugin;

public final class MelonRanks extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("MelonRanks ha sido activado correctamente.");

        saveDefaultConfig();
    }

    @Override
    public void onDisable() {
        getLogger().info("MelonRanks ha sido desactivado.");
    }
}
