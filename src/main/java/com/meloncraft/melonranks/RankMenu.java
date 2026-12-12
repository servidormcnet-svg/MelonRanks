package com.meloncraft.melonranks;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class RankMenu {

    private final MelonRanks plugin;

    public RankMenu(MelonRanks plugin) {
        this.plugin = plugin;
    }

    public void open(Player player) {

        Inventory inventory = Bukkit.createInventory(
                null,
                54,
                "§2§lMelonRanks §8» §0Rangos"
        );

        // Fondo decorativo.
        ItemStack filler = createItem(
                Material.GRAY_STAINED_GLASS_PANE,
                "§8 "
        );

        for (int i = 0; i < 54; i++) {
            inventory.setItem(i, filler);
        }

        // Mostrar rangos existentes.
        int slot = 10;

        for (Rank rank : plugin.getRankManager()
                .getRanks().values()) {

            ItemStack item = createItem(
                    Material.NAME_TAG,
                    "§a" + rank.getDisplay(),
                    "§7ID: §f" + rank.getId(),
                    "§7Prefijo: §f" + rank.getPrefix(),
                    "§7Prioridad: §f" + rank.getPriority(),
                    "",
                    "§eClic para administrar"
            );

            inventory.setItem(slot, item);

            slot++;

            if (slot == 17 || slot == 26 || slot == 35
                    || slot == 44) {
                slot += 2;
            }

            if (slot >= 44) {
                break;
            }
        }

        inventory.setItem(49, createItem(
                Material.EMERALD,
                "§a§lCrear rango",
                "§7Próximamente: creación desde el menú."
        ));

        player.openInventory(inventory);
    }

    private ItemStack createItem(
            Material material,
            String name,
            String... lore
    ) {

        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();

        meta.setDisplayName(name);

        List<String> lines = new ArrayList<>();

        for (String line : lore) {
            lines.add(line);
        }

        meta.setLore(lines);
        item.setItemMeta(meta);

        return item;
    }
}
