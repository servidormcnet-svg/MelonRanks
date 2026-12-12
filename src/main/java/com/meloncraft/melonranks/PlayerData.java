
package com.meloncraft.melonranks;

import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.UUID;

public class PlayerData {

    private final MelonRanks plugin;
    private final File file;
    private YamlConfiguration data;

    public PlayerData(MelonRanks plugin) {
        this.plugin = plugin;
        this.file = new File(
                plugin.getDataFolder(),
                "players.yml"
        );
        load();
    }

    public void load() {
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            } catch (Exception e) {
                plugin.getLogger().severe(
                        "No se pudo crear players.yml"
                );
            }
        }

        data = YamlConfiguration.loadConfiguration(file);
    }

    public void save() {
        try {
            data.save(file);
        } catch (Exception e) {
            plugin.getLogger().severe(
                    "Error guardando jugadores: " + e.getMessage()
            );
        }
    }

    public void setRank(UUID uuid, String rank, long expiration) {
        String path = "players." + uuid;

        data.set(path + ".rank", rank);
        data.set(path + ".expiration",
                expiration == 0 ? null : expiration);

        save();
    }

    public String getRank(UUID uuid) {
        String path = "players." + uuid;

        String defaultRank = plugin.getConfig()
                .getString("settings.default-rank", "jugador");

        String rank = data.getString(
                path + ".rank",
                defaultRank
        );

        long expiration = data.getLong(
                path + ".expiration", 0
        );

        if (expiration > 0 &&
                System.currentTimeMillis() >= expiration) {

            setRank(uuid, defaultRank, 0);
            return defaultRank;
        }

        return rank;
    }

    public long getExpiration(UUID uuid) {
        return data.getLong(
                "players." + uuid + ".expiration", 0
        );
    }

    public boolean hasTemporaryRank(UUID uuid) {
        return getExpiration(uuid) > 0;
    }
}
