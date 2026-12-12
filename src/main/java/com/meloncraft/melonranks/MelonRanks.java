package com.meloncraft.melonranks;

import org.bukkit.plugin.java.JavaPlugin;

public final class MelonRanks extends JavaPlugin {

    private RankManager rankManager;
    private PlayerData playerData;
    private RankPlaceholders rankPlaceholders;
    private PermissionManager permissionManager;
    private PlayerPermissionListener playerPermissionListener;

    @Override
    public void onEnable() {

        saveDefaultConfig();

        if (!getDataFolder().exists()) {
            getDataFolder().mkdirs();
        }

        if (getResource("ranks.yml") != null) {
            saveResource("ranks.yml", false);
        }

        rankManager = new RankManager(this);
        playerData = new PlayerData(this);
        rankPlaceholders = new RankPlaceholders(this);
        permissionManager = new PermissionManager(this);

        playerPermissionListener = new PlayerPermissionListener(this);

        getServer().getPluginManager().registerEvents(
                playerPermissionListener, this
        );

        if (getCommand("mr") != null) {
            getCommand("mr").setExecutor(new RankCommand(this));
        }

        // Revisar rangos temporales cada segundo.
        getServer().getScheduler().runTaskTimer(
                this,
                new RankExpirationTask(this),
                20L,
                20L
        );

        getLogger().info("--------------------------------");
        getLogger().info("       MelonRanks ACTIVADO");
        getLogger().info("       MelonCraft Network");
        getLogger().info("--------------------------------");
    }

    @Override
    public void onDisable() {

        if (playerPermissionListener != null) {
            playerPermissionListener.removeAll();
        }

        if (rankManager != null) {
            rankManager.save();
        }

        if (playerData != null) {
            playerData.save();
        }

        getLogger().info("MelonRanks desactivado.");
    }

    public RankManager getRankManager() {
        return rankManager;
    }

    public PlayerData getPlayerData() {
        return playerData;
    }

    public RankPlaceholders getRankPlaceholders() {
        return rankPlaceholders;
    }

    public PermissionManager getPermissionManager() {
        return permissionManager;
    }

    public PlayerPermissionListener getPlayerPermissionListener() {
        return playerPermissionListener;
    }
}
