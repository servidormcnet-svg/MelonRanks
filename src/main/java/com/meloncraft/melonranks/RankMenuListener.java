package com.meloncraft.melonranks;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;

public class RankMenuListener implements Listener {

    private final MelonRanks plugin;

    public RankMenuListener(MelonRanks plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {

        String title = event.getView().getTitle();

        if (!title.equals("§2§lMelonRanks §8» §0Rangos")) {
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

        if (slot == 49) {
            player.closeInventory();
            player.sendMessage("§aUsa /mr create <id> <nombre>");
            return;
        }

        int currentSlot = 10;

        for (Rank rank : plugin.getRankManager().getRanks().values()) {

            if (currentSlot == slot) {
                player.closeInventory();
                plugin.getRankEditorMenu().open(player, rank);
                return;
            }

            currentSlot++;

            if (currentSlot == 17 || currentSlot == 26
                    || currentSlot == 35 || currentSlot == 44) {
                currentSlot += 2;
            }

            if (currentSlot >= 44) {
                break;
            }
        }
    }

    @EventHandler
    public void onInventoryDrag(InventoryDragEvent event) {

        if (event.getView().getTitle()
                .equals("§2§lMelonRanks §8» §0Rangos")) {
            event.setCancelled(true);
        }
    }
}
