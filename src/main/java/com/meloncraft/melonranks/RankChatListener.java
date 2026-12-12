package com.meloncraft.melonranks;

import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class RankChatListener implements Listener {

    private final MelonRanks plugin;

    public RankChatListener(MelonRanks plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onChat(AsyncChatEvent event) {

        if (!plugin.getConfig().getBoolean("chat.enabled", true)) {
            return;
        }

        Player player = event.getPlayer();

        String message = PlainTextComponentSerializer
                .plainText()
                .serialize(event.message());

        String format = plugin.getConfig().getString(
                "chat.format",
                "%melonranks_prefix% &f%player_name% &8» &7%message%"
        );

        format = plugin.getRankPlaceholders()
                .apply(player, format);

        format = format.replace("%player_name%", player.getName());
        format = format.replace("%message%", message);

        Component result = ColorManager.color(format);

        event.renderer((source, displayName, originalMessage, viewer) -> result);
    }
}
