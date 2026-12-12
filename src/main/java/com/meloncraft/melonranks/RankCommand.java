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
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args
    ) {

        if (!sender.hasPermission("melonranks.admin")) {
            sender.sendMessage("§cNo tienes permiso.");
            return true;
        }

        if (args.length == 0) {

    if (sender instanceof Player player) {
        plugin.getRankMenu().open(player);
    } else {
        sender.sendMessage("§a§lMelonRanks §8» §fComandos:");
        sender.sendMessage("§a/mr create <id> <nombre>");
        sender.sendMessage("§a/mr delete <id>");
        sender.sendMessage("§a/mr list");
        sender.sendMessage("§a/mr info <id>");
        sender.sendMessage("§a/mr set <jugador> <rango>");
        sender.sendMessage("§a/mr temp <jugador> <rango> <tiempo>");
    }

    return true;
        }

        switch (args[0].toLowerCase()) {

            case "create": {
                if (args.length < 3) {
                    sender.sendMessage("§cUso: /mr create <id> <nombre>");
                    return true;
                }

                String name = String.join(
                        " ", Arrays.copyOfRange(args, 2, args.length)
                );

                if (plugin.getRankManager().createRank(args[1], name)) {
                    sender.sendMessage("§aRango creado correctamente.");
                } else {
                    sender.sendMessage("§cEse rango ya existe o el ID no es válido.");
                }
                break;
            }

            case "delete": {
                if (args.length < 2) {
                    sender.sendMessage("§cUso: /mr delete <id>");
                    return true;
                }

                if (plugin.getRankManager().deleteRank(args[1])) {
                    sender.sendMessage("§cRango eliminado.");
                } else {
                    sender.sendMessage("§cEse rango no existe.");
                }
                break;
            }

            case "list": {
                sender.sendMessage("§a§lRangos disponibles:");
                for (Rank rank : plugin.getRankManager().getRanks().values()) {
                    sender.sendMessage("§7- §f" + rank.getId()
                            + " §8| §7" + rank.getDisplay());
                }
                break;
            }

            case "info": {
                if (args.length < 2) {
                    sender.sendMessage("§cUso: /mr info <id>");
                    return true;
                }

                Rank rank = plugin.getRankManager().getRank(args[1]);

                if (rank == null) {
                    sender.sendMessage("§cEse rango no existe.");
                    return true;
                }

                sender.sendMessage("§aRango: §f" + rank.getDisplay());
                sender.sendMessage("§7ID: §f" + rank.getId());
                sender.sendMessage("§7Prefijo: §f" + rank.getPrefix());
                sender.sendMessage("§7Padre: §f" + rank.getParent());
                sender.sendMessage("§7Prioridad: §f" + rank.getPriority());
                break;
            }

            case "set": {
                if (args.length < 3) {
                    sender.sendMessage("§cUso: /mr set <jugador> <rango>");
                    return true;
                }

                Player target = Bukkit.getPlayerExact(args[1]);
                Rank rank = plugin.getRankManager().getRank(args[2]);

                if (target == null) {
                    sender.sendMessage("§cEl jugador debe estar conectado.");
                    return true;
                }

                if (rank == null) {
                    sender.sendMessage("§cEse rango no existe.");
                    return true;
                }

                plugin.getPlayerData().setRank(
                        target.getUniqueId(), rank.getId(), 0
                );

                plugin.getPlayerPermissionListener().applyPermissions(target);

                sender.sendMessage("§aRango actualizado para " + target.getName());
                target.sendMessage("§aTu rango ahora es: " + rank.getDisplay());
                break;
            }

            case "temp": {
                if (args.length < 4) {
                    sender.sendMessage("§cUso: /mr temp <jugador> <rango> <tiempo>");
                    sender.sendMessage("§7Ejemplo: /mr temp Steve vip 7d");
                    return true;
                }

                Player target = Bukkit.getPlayerExact(args[1]);
                Rank rank = plugin.getRankManager().getRank(args[2]);

                if (target == null) {
                    sender.sendMessage("§cEl jugador debe estar conectado.");
                    return true;
                }

                if (rank == null) {
                    sender.sendMessage("§cEse rango no existe.");
                    return true;
                }

                long duration = parseDuration(args[3]);

                if (duration <= 0) {
                    sender.sendMessage("§cTiempo inválido. Usa 30m, 2h, 7d o 1w.");
                    return true;
                }

                long expiration = System.currentTimeMillis() + duration;

                plugin.getPlayerData().setRank(
                        target.getUniqueId(), rank.getId(), expiration
                );

                plugin.getPlayerPermissionListener().applyPermissions(target);

                sender.sendMessage("§aRango temporal entregado a "
                        + target.getName() + " por " + args[3] + ".");
                target.sendMessage("§aRecibiste el rango " + rank.getDisplay()
                        + " por " + args[3] + ".");
                break;
            }

            default:
                sender.sendMessage("§cComando desconocido. Usa /mr.");
                break;
        }

        return true;
    }

    private long parseDuration(String input) {
        try {
            String value = input.toLowerCase();
            long amount = Long.parseLong(value.substring(0, value.length() - 1));
            char unit = value.charAt(value.length() - 1);

            switch (unit) {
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
