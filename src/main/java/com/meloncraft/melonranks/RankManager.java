
package com.meloncraft.melonranks;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.*;

public class RankManager {

    private final MelonRanks plugin;
    private final File file;
    private final Map<String, Rank> ranks = new LinkedHashMap<>();

    public RankManager(MelonRanks plugin) {
        this.plugin = plugin;
        this.file = new File(plugin.getDataFolder(), "ranks.yml");
        load();
    }

    public void load() {
        ranks.clear();

        if (!file.exists()) {
            plugin.saveResource("ranks.yml", false);
        }

        YamlConfiguration config =
                YamlConfiguration.loadConfiguration(file);

        ConfigurationSection section =
                config.getConfigurationSection("ranks");

        if (section == null) return;

        for (String id : section.getKeys(false)) {
            ConfigurationSection data =
                    section.getConfigurationSection(id);

            if (data == null) continue;

            Rank rank = new Rank(id);

            rank.setDisplay(data.getString("display", id));
            rank.setPrefix(data.getString("prefix", ""));
            rank.setSuffix(data.getString("suffix", ""));
            rank.setColor(data.getString("color", "&f"));
            rank.setPriority(data.getInt("priority", 0));
            rank.setParent(data.getString("parent", ""));

            rank.getPermissions().addAll(
                    data.getStringList("permissions")
            );

            ranks.put(id.toLowerCase(Locale.ROOT), rank);
        }
    }

    public void save() {
        YamlConfiguration config = new YamlConfiguration();

        for (Rank rank : ranks.values()) {
            String path = "ranks." + rank.getId() + ".";

            config.set(path + "display", rank.getDisplay());
            config.set(path + "prefix", rank.getPrefix());
            config.set(path + "suffix", rank.getSuffix());
            config.set(path + "color", rank.getColor());
            config.set(path + "priority", rank.getPriority());
            config.set(path + "parent", rank.getParent());

            config.set(path + "permissions",
                    new ArrayList<>(rank.getPermissions()));
        }

        try {
            config.save(file);
        } catch (Exception e) {
            plugin.getLogger().severe(
                    "Error guardando rangos: " + e.getMessage()
            );
        }
    }

    public Rank getRank(String id) {
        return ranks.get(id.toLowerCase(Locale.ROOT));
    }

    public Map<String, Rank> getRanks() {
        return Collections.unmodifiableMap(ranks);
    }

    public boolean createRank(String id, String display) {
        id = id.toLowerCase(Locale.ROOT);

        if (id.isBlank() || ranks.containsKey(id)) {
            return false;
        }

        Rank rank = new Rank(id);
        rank.setDisplay(display);
        rank.setPrefix("&8[" + display + "&8]");
        rank.setSuffix("");
        rank.setColor("&f");
        rank.setPriority(0);
        rank.setParent("");

        ranks.put(id, rank);
        save();

        return true;
    }

    public boolean deleteRank(String id) {
        if (!ranks.containsKey(id.toLowerCase(Locale.ROOT))) {
            return false;
        }

        ranks.remove(id.toLowerCase(Locale.ROOT));
        save();

        return true;
    }
}
