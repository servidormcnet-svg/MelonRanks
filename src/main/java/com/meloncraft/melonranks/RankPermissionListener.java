
package com.meloncraft.melonranks;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;

public class RankPermissionListener implements Listener {

    private final MelonRanks plugin;

    public RankPermissionListener(MelonRanks plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {

        String title = event.getView().getTitle();

        if (!title.startsWith("§2§lPermisos: §f")) {
            return;
        }

        event.setCancelled(true);

        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }

        int slot = event.getRawSlot();

        if (slot < 0 || slot >= event.getView().getTopInventory().getSize()) {
            return;
        }

        String rankId = title.replace("§2§lPermisos: §f", "");
        Rank rank = plugin.getRankManager().getRank(rankId);

        if (rank == null) {
            player.closeInventory();
            player.sendMessage("§cEse rango ya no existe.");
            return;
        }

        switch (slot) {

            case 11:
                player.closeInventory();
                player.sendMessage("§aPara agregar un permiso:");
                player.sendMessage("§e/mr permission add " + rankId + " <permiso>");
                break;

            case 13:
                player.closeInventory();
                player.sendMessage("§a§lPermisos de " + rank.getDisplay());

                if (rank.getPermissions().isEmpty()) {
                    player.sendMessage("§7Este rango no tiene permisos directos.");
                } else {
                    for (String permission : rank.getPermissions()) {
                        player.sendMessage("§8- §f" + permission);
                    }
                }
                break;

            case 15:
                player.closeInventory();
                player.sendMessage("§cPara eliminar un permiso:");
                player.sendMessage("§e/mr permission remove " + rankId + " <permiso>");
                break;

            case 22:
                plugin.getRankEditorMenu().open(player, rank);
                break;

            default:
                break;
        }
    }

    @EventHandler
    public void onDrag(InventoryDragEvent event) {

        if (event.getView().getTitle()
                .startsWith("§2§lPermisos: §f")) {
            event.setCancelled(true);
        }
    }
}
