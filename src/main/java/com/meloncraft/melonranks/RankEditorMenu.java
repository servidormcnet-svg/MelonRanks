
package com.meloncraft.melonranks;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;

public class RankEditorMenu {

    private final MelonRanks plugin;

    public RankEditorMenu(MelonRanks plugin) {
        this.plugin = plugin;
    }

    public void open(Player player, Rank rank) {

        Inventory inventory = Bukkit.createInventory(
                null,
                27,
                "§2§lEditar: §f" + rank.getId()
        );

        inventory.setItem(10, createItem(
                Material.NAME_TAG,
                "§aCambiar prefijo",
                "§7Actual: §f" + rank.getPrefix(),
                "§e/mr prefix " + rank.getId() + " <texto>"
        ));

        inventory.setItem(12, createItem(
                Material.PAPER,
                "§aCambiar sufijo",
                "§7Actual: §f" + rank.getSuffix(),
                "§e/mr suffix " + rank.getId() + " <texto>"
        ));

        inventory.setItem(14, createItem(
                Material.LEATHER_CHESTPLATE,
                "§aCambiar color HEX",
                "§7Actual: §f" + rank.getColor(),
                "§e/mr color " + rank.getId() + " <#HEX>"
        ));

        inventory.setItem(16, createItem(
                Material.BOOK,
                "§aCambiar rango padre",
                "§7Actual: §f" + rank.getParent(),
                "§e/mr parent " + rank.getId() + " <rango>"
        ));

        inventory.setItem(20, createItem(
                Material.ENCHANTED_BOOK,
                "§b§lAdministrar permisos",
                "§7Permisos directos: §f"
                        + rank.getPermissions().size(),
                "§eClic para abrir"
        ));

        inventory.setItem(22, createItem(
                Material.ARROW,
                "§cVolver",
                "§7Volver a la lista de rangos."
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
        meta.setLore(Arrays.asList(lore));

        item.setItemMeta(meta);
        return item;
    }
}
