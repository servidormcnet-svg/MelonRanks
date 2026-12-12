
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

                String previousRank = plugin.getPlayerData()
                        .restorePreviousRank(uuid);

                plugin.getPlayerPermissionListener()
                        .applyPermissions(player);

                Rank rank = plugin.getRankManager()
                        .getRank(previousRank);

                String display = rank != null
                        ? rank.getDisplay()
                        : previousRank;

                player.sendMessage(
                        "§aTu rango temporal terminó. Tu rango anterior es: "
                                + display
                );
            }
        }
    }
}
