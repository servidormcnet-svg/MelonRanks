
package com.meloncraft.melonranks;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;

public class RankEditorListener implements Listener {

    private final MelonRanks plugin;

    public RankEditorListener(MelonRanks plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {

        String title = event.getView().getTitle();

        if (!title.startsWith("§2§lEditar: §f")) {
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

        String rankId = title.replace("§2§lEditar: §f", "");
        Rank rank = plugin.getRankManager().getRank(rankId);

        if (rank == null) {
            player.closeInventory();
            player.sendMessage("§cEse rango ya no existe.");
            return;
        }

        switch (slot) {

            case 10:
                player.closeInventory();
                player.sendMessage("§aPara cambiar el prefijo usa:");
                player.sendMessage("§e/mr prefix " + rankId + " <texto>");
                break;

            case 12:
                player.closeInventory();
                player.sendMessage("§aPara cambiar el sufijo usa:");
                player.sendMessage("§e/mr suffix " + rankId + " <texto>");
                break;

            case 14:
                player.closeInventory();
                player.sendMessage("§aPara cambiar el color usa:");
                player.sendMessage("§e/mr color " + rankId + " <#HEX>");
                break;

            case 16:
                player.closeInventory();
                player.sendMessage("§aPara cambiar el rango padre usa:");
                player.sendMessage("§e/mr parent " + rankId + " <rango>");
                break;

            case 20:
                plugin.getRankPermissionMenu().open(player, rank);
                break;

            case 22:
                plugin.getRankMenu().open(player);
                break;

            default:
                break;
        }
    }

    @EventHandler
    public void onDrag(InventoryDragEvent event) {

        if (event.getView().getTitle().startsWith("§2§lEditar: §f")) {
            event.setCancelled(true);
        }
    }
}
