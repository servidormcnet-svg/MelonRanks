package com.meloncraft.melonranks;

import org.bukkit.entity.Player;

public class RankPlaceholders {

    private final MelonRanks plugin;

    public RankPlaceholders(MelonRanks plugin) {
        this.plugin = plugin;
    }

    public String apply(Player player, String text) {
        if (player == null || text == null) {
            return text;
        }

        String rankId = plugin.getPlayerData().getRank(player.getUniqueId());
        Rank rank = plugin.getRankManager().getRank(rankId);

        if (rank == null) {
            return text;
        }

        text = text.replace("%melonranks_rank%", rank.getDisplay());
        text = text.replace("%melonranks_prefix%", rank.getPrefix());
        text = text.replace("%melonranks_suffix%", rank.getSuffix());
        text = text.replace("%melonranks_rank_color%", rank.getColor());

        return text;
    }
}
