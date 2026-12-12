
package com.meloncraft.melonranks;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.permissions.PermissionAttachment;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerPermissionListener implements Listener {

    private final MelonRanks plugin;

    private final Map<UUID, PermissionAttachment> attachments =
            new HashMap<>();

    public PlayerPermissionListener(MelonRanks plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        applyPermissions(event.getPlayer());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        removePermissions(event.getPlayer());
    }

    public void applyPermissions(Player player) {

        removePermissions(player);

        String rankId = plugin.getPlayerData()
                .getRank(player.getUniqueId());

        PermissionAttachment attachment =
                player.addAttachment(plugin);

        for (String permission : plugin.getPermissionManager()
                .getPermissions(rankId)) {

            if (!permission.equals("*")) {
                attachment.setPermission(permission, true);
            }
        }

        attachments.put(player.getUniqueId(), attachment);
    }

    public void refreshAll() {
        for (Player player : plugin.getServer().getOnlinePlayers()) {
            applyPermissions(player);
        }
    }

    public void removePermissions(Player player) {

        PermissionAttachment attachment =
                attachments.remove(player.getUniqueId());

        if (attachment != null) {
            player.removeAttachment(attachment);
        }
    }

    public void removeAll() {
        for (Player player : plugin.getServer().getOnlinePlayers()) {
            removePermissions(player);
        }
    }
}
