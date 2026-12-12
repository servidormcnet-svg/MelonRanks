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

        if (!event.getView().getTitle()
                .equals("§2§lMelonRanks §8» §0Rangos")) {
            return;
        }

        event.setCancelled(true);

        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }

        int slot = event.getRawSlot();

        if (slot == 49) {
            player.closeInventory();
            player.sendMessage("§aPara crear un rango usa:");
            player.sendMessage("§e/mr create <id> <nombre>");
            return;
        }

        if (slot < 0 || slot >= 54) {
            return;
        }

        Rank selected = null;
        int currentSlot = 10;

        for (Rank rank : plugin.getRankManager()
                .getRanks().values()) {

            if (currentSlot == slot) {
                selected = rank;
                break;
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

        if (selected != null) {
            player.closeInventory();

            player.sendMessage("§a§lMelonRanks");
            player.sendMessage("§7Rango seleccionado: §f"
                    + selected.getDisplay());
            player.sendMessage("§e/mr info " + selected.getId());
            player.sendMessage("§e/mr delete " + selected.getId());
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
