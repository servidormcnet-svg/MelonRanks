package com.meloncraft.melonranks;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.UUID;

public class RankExpirationTask implements Runnable {

    private final MelonRanks plugin;

    public RankExpirationTask(MelonRanks plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {

        long now = System.currentTimeMillis();

        for (Player player : Bukkit.getOnlinePlayers()) {

            UUID uuid = player.getUniqueId();

            long expiration = plugin.getPlayerData()
                    .getExpiration(uuid);

            if (expiration > 0 && now >= expiration) {

                String defaultRank = plugin.getConfig()
                        .getString("settings.default-rank", "jugador");

                plugin.getPlayerData().setRank(
                        uuid, defaultRank, 0
                );

                plugin.getPlayerPermissionListener()
                        .applyPermissions(player);

                player.sendMessage(
                        "§cTu rango temporal ha expirado."
                );
            }
        }
    }
}
