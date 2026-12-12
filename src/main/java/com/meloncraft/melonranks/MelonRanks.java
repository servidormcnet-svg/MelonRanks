
package com.meloncraft.melonranks;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;

public class RankCommand implements CommandExecutor {

    private final MelonRanks plugin;

    public RankCommand(MelonRanks plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command,
                             String label, String[] args) {

        if (!sender.hasPermission("melonranks.admin")) {
            sender.sendMessage("§cNo tienes permiso.");
            return true;
        }

        if (args.length == 0) {
            if (sender instanceof Player player) {
                plugin.getRankMenu().open(player);
            } else {
                sender.sendMessage("§aUsa /mr para abrir el menú.");
            }
            return true;
        }

        switch (args[0].toLowerCase()) {

            case "create": {
                if (args.length < 3) {
                    sender.sendMessage("§c/mr create <id> <nombre>");
                    return true;
                }

                String name = String.join(" ",
                        Arrays.copyOfRange(args, 2, args.length));

                sender.sendMessage(plugin.getRankManager()
                        .createRank(args[1], name)
                        ? "§aRango creado." : "§cNo se pudo crear.");
                break;
            }

            case "delete": {
                if (args.length < 2) {
                    sender.sendMessage("§c/mr delete <id>");
                    return true;
                }

                sender.sendMessage(plugin.getRankManager()
                        .deleteRank(args[1])
                        ? "§cRango eliminado." : "§cNo existe.");
                break;
            }

            case "list": {
                sender.sendMessage("§a§lRangos:");

                for (Rank rank : plugin.getRankManager()
                        .getRanks().values()) {
                    sender.sendMessage("§7- §f" + rank.getId()
                            + " §8| " + rank.getDisplay());
                }
                break;
            }

            case "info": {
                if (args.length < 2) {
                    sender.sendMessage("§c/mr info <id>");
                    return true;
                }

                Rank rank = plugin.getRankManager().getRank(args[1]);

                if (rank == null) {
                    sender.sendMessage("§cRango inexistente.");
                    return true;
                }

                sender.sendMessage("§aRango: " + rank.getDisplay());
                sender.sendMessage("§7Prefijo: " + rank.getPrefix());
                sender.sendMessage("§7Sufijo: " + rank.getSuffix());
                sender.sendMessage("§7Color: " + rank.getColor());
                sender.sendMessage("§7Padre: " + rank.getParent());
                break;
            }

            case "set":
            case "temp": {

                boolean temporary = args[0].equalsIgnoreCase("temp");

                if (args.length < (temporary ? 4 : 3)) {
                    sender.sendMessage(temporary
                            ? "§c/mr temp <jugador> <rango> <tiempo>"
                            : "§c/mr set <jugador> <rango>");
                    return true;
                }

                Player target = Bukkit.getPlayerExact(args[1]);
                Rank rank = plugin.getRankManager().getRank(args[2]);

                if (target == null || rank == null) {
                    sender.sendMessage(
                            "§cJugador desconectado o rango inexistente."
                    );
                    return true;
                }

                long expiration = 0;

                if (temporary) {

                    long duration = parseDuration(args[3]);

                    if (duration <= 0) {
                        sender.sendMessage(
                                "§cTiempo inválido. Usa 30m, 2h, 7d o 1w."
                        );
                        return true;
                    }

                    expiration = System.currentTimeMillis() + duration;

                    plugin.getPlayerData().setTemporaryRank(
                            target.getUniqueId(),
                            rank.getId(),
                            expiration
                    );

                } else {

                    plugin.getPlayerData().setRank(
                            target.getUniqueId(),
                            rank.getId(),
                            0
                    );
                }

                plugin.getPlayerPermissionListener()
                        .applyPermissions(target);

                sender.sendMessage("§aRango actualizado para "
                        + target.getName() + ".");

                target.sendMessage("§aTu rango ahora es: "
                        + rank.getDisplay());

                break;
            }

            case "prefix":
            case "suffix":
            case "color":
            case "parent": {

                if (args.length < 3) {
                    sender.sendMessage("§c/mr " + args[0]
                            + " <rango> <valor>");
                    return true;
                }

                Rank rank = plugin.getRankManager().getRank(args[1]);

                if (rank == null) {
                    sender.sendMessage("§cEse rango no existe.");
                    return true;
                }

                String value = String.join(" ",
                        Arrays.copyOfRange(args, 2, args.length));

                switch (args[0].toLowerCase()) {

                    case "prefix":
                        rank.setPrefix(value);
                        break;

                    case "suffix":
                        rank.setSuffix(value);
                        break;

                    case "color":

                        if (!value.matches("#[A-Fa-f0-9]{6}")) {
                            sender.sendMessage(
                                    "§cUsa un HEX válido, ejemplo #35C978."
                            );
                            return true;
                        }

                        rank.setColor(value);
                        break;

                    case "parent":

                        if (!value.equalsIgnoreCase("none")
                                && plugin.getRankManager()
                                .getRank(value) == null) {

                            sender.sendMessage(
                                    "§cEl rango padre no existe."
                            );
                            return true;
                        }

                        rank.setParent(
                                value.equalsIgnoreCase("none") ? "" : value
                        );
                        break;
                }

                plugin.getRankManager().save();

                plugin.getPlayerPermissionListener().refreshAll();

                sender.sendMessage(
                        "§aRango actualizado correctamente."
                );

                break;
            }

            case "gradient": {

                if (args.length < 4) {
                    sender.sendMessage(
                            "§c/mr gradient <rango> <#inicio> <#fin>"
                    );
                    return true;
                }

                Rank rank = plugin.getRankManager().getRank(args[1]);

                if (rank == null) {
                    sender.sendMessage("§cEse rango no existe.");
                    return true;
                }

                if (!args[2].matches("#[A-Fa-f0-9]{6}")
                        || !args[3].matches("#[A-Fa-f0-9]{6}")) {

                    sender.sendMessage("§cColores HEX inválidos.");
                    return true;
                }

                rank.setPrefix(ColorManager.gradient(
                        rank.getDisplay(),
                        args[2],
                        args[3]
                ));

                plugin.getRankManager().save();

                sender.sendMessage(
                        "§aDegradado aplicado al prefijo."
                );

                break;
            }

            case "permission": {

                if (args.length < 4) {
                    sender.sendMessage("§cUsa:");
                    sender.sendMessage(
                            "§e/mr permission add <rango> <permiso>"
                    );
                    sender.sendMessage(
                            "§e/mr permission remove <rango> <permiso>"
                    );
                    return true;
                }

                Rank rank = plugin.getRankManager().getRank(args[2]);

                if (rank == null) {
                    sender.sendMessage("§cEse rango no existe.");
                    return true;
                }

                String permission = args[3].toLowerCase();

                if (args[1].equalsIgnoreCase("add")) {

                    rank.getPermissions().add(permission);

                    plugin.getRankManager().save();

                    plugin.getPlayerPermissionListener()
                            .refreshAll();

                    sender.sendMessage(
                            "§aPermiso agregado: §f" + permission
                    );

                } else if (args[1].equalsIgnoreCase("remove")) {

                    if (rank.getPermissions().remove(permission)) {

                        plugin.getRankManager().save();

                        plugin.getPlayerPermissionListener()
                                .refreshAll();

                        sender.sendMessage(
                                "§cPermiso eliminado: §f" + permission
                        );

                    } else {
                        sender.sendMessage(
                                "§cEse rango no tiene ese permiso directo."
                        );
                    }

                } else {
                    sender.sendMessage("§cUsa add o remove.");
                }

                break;
            }

            default:
                sender.sendMessage(
                        "§cComando desconocido. Usa /mr."
                );
                break;
        }

        return true;
    }

    private long parseDuration(String input) {

        try {

            String value = input.toLowerCase();

            long amount = Long.parseLong(
                    value.substring(0, value.length() - 1)
            );

            if (amount <= 0) {
                return -1;
            }

            switch (value.charAt(value.length() - 1)) {

                case 'm':
                    return TimeUnit.MINUTES.toMillis(amount);

                case 'h':
                    return TimeUnit.HOURS.toMillis(amount);

                case 'd':
                    return TimeUnit.DAYS.toMillis(amount);

                case 'w':
                    return TimeUnit.DAYS.toMillis(amount * 7);

                default:
                    return -1;
            }

        } catch (Exception e) {
            return -1;
        }
    }
}
