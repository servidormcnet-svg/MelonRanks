package com.meloncraft.melonranks;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class RankPermissionMenu {

    private final MelonRanks plugin;

    public RankPermissionMenu(MelonRanks plugin) {
        this.plugin = plugin;
    }

    public void open(Player player, Rank rank) {

        Inventory inventory = Bukkit.createInventory(
                null,
                27,
                "§2§lPermisos: §f" + rank.getId()
        );

        inventory.setItem(11, createItem(
                Material.WRITABLE_BOOK,
                "§aAgregar permiso",
                "§7Usa el comando:",
                "§e/mr permission add " + rank.getId() + " <permiso>"
        ));

        inventory.setItem(13, createItem(
                Material.BOOK,
                "§eVer permisos",
                "§7Permisos directos del rango: "
                        + rank.getPermissions().size()
        ));

        inventory.setItem(15, createItem(
                Material.BARRIER,
                "§cEliminar permiso",
                "§7Usa el comando:",
                "§e/mr permission remove " + rank.getId() + " <permiso>"
        ));

        inventory.setItem(22, createItem(
                Material.ARROW,
                "§cVolver",
                "§7Volver a editar el rango."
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
