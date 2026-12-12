
package com.meloncraft.melonranks;

import org.bukkit.plugin.java.JavaPlugin;

public final class MelonRanks extends JavaPlugin {

    private RankManager rankManager;
    private PlayerData playerData;
    private RankPlaceholders rankPlaceholders;
    private PermissionManager permissionManager;
    private PlayerPermissionListener playerPermissionListener;
    private RankMenu rankMenu;
    private RankEditorMenu rankEditorMenu;
    private RankPermissionMenu rankPermissionMenu;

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

        rankMenu = new RankMenu(this);
        rankEditorMenu = new RankEditorMenu(this);
        rankPermissionMenu = new RankPermissionMenu(this);

        getServer().getPluginManager().registerEvents(
                playerPermissionListener, this
        );

        getServer().getPluginManager().registerEvents(
                new RankMenuListener(this), this
        );

        getServer().getPluginManager().registerEvents(
                new RankEditorListener(this), this
        );

        getServer().getPluginManager().registerEvents(
                new RankPermissionListener(this), this
        );

        getServer().getPluginManager().registerEvents(
                new RankChatListener(this), this
        );

        getServer().getScheduler().runTaskTimer(
                this,
                new RankExpirationTask(this),
                20L,
                20L
        );

        if (getCommand("mr") != null) {

            getCommand("mr").setExecutor(
                    new RankCommand(this)
            );

            getCommand("mr").setTabCompleter(
                    new RankTabCompleter(this)
            );

        } else {
            getLogger().severe("El comando /mr no está registrado en plugin.yml");
        }

        getLogger().info("MelonRanks ACTIVADO correctamente.");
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

    public RankMenu getRankMenu() {
        return rankMenu;
    }

    public RankEditorMenu getRankEditorMenu() {
        return rankEditorMenu;
    }

    public RankPermissionMenu getRankPermissionMenu() {
        return rankPermissionMenu;
    }
}
