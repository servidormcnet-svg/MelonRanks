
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
        this.file = new File(plugin.getDataFolder(), "players.yml");
        load();
    }

    public void load() {
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            } catch (Exception e) {
                plugin.getLogger().severe(
                        "No se pudo crear players.yml: " + e.getMessage()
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
        data.set(path + ".expiration", expiration == 0 ? null : expiration);

        save();
    }

    public void setTemporaryRank(
            UUID uuid,
            String rank,
            long expiration
    ) {

        String path = "players." + uuid;

        String currentRank = getRank(uuid);

        if (getExpiration(uuid) == 0) {
            data.set(path + ".previous-rank", currentRank);
        }

        data.set(path + ".rank", rank);
        data.set(path + ".expiration", expiration);

        save();
    }

    public String getRank(UUID uuid) {

        String path = "players." + uuid;

        String defaultRank = plugin.getConfig()
                .getString("settings.default-rank", "jugador");

        String rank = data.getString(path + ".rank", defaultRank);

        long expiration = data.getLong(path + ".expiration", 0);

        if (expiration > 0
                && System.currentTimeMillis() >= expiration) {

            return restorePreviousRank(uuid);
        }

        return rank;
    }

    public String restorePreviousRank(UUID uuid) {

        String path = "players." + uuid;

        String defaultRank = plugin.getConfig()
                .getString("settings.default-rank", "jugador");

        String previousRank = data.getString(
                path + ".previous-rank",
                defaultRank
        );

        data.set(path + ".rank", previousRank);
        data.set(path + ".previous-rank", null);
        data.set(path + ".expiration", null);

        save();

        return previousRank;
    }

    public long getExpiration(UUID uuid) {
        return data.getLong("players." + uuid + ".expiration", 0);
    }

    public boolean hasTemporaryRank(UUID uuid) {
        return getExpiration(uuid) > 0;
    }
}
