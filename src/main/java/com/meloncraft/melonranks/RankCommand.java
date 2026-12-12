
package com.meloncraft.melonranks;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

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

        if (args.length == 0) {
            sender.sendMessage("§a§lMelonRanks §8» §fComandos:");
            sender.sendMessage("§a/mr create <id> <nombre>");
            sender.sendMessage("§a/mr delete <id>");
            sender.sendMessage("§a/mr list");
            sender.sendMessage("§a/mr info <id>");
            sender.sendMessage("§a/mr set <jugador> <rango>");
            return true;
        }

        if (!sender.hasPermission("melonranks.admin")) {
            sender.sendMessage("§cNo tienes permiso.");
            return true;
        }

        switch (args[0].toLowerCase()) {

            case "create":

                if (args.length < 3) {
                    sender.sendMessage("§cUso: /mr create <id> <nombre>");
                    return true;
                }

                String name = String.join(
                        " ",
                        java.util.Arrays.copyOfRange(args, 2, args.length)
                );

                if (plugin.getRankManager().createRank(args[1], name)) {
                    sender.sendMessage("§aRango creado correctamente.");
                } else {
                    sender.sendMessage("§cEse rango ya existe o el ID no es válido.");
                }
                break;

            case "delete":

                if (args.length < 2) {
                    sender.sendMessage("§cUso: /mr delete <id>");
                    return true;
                }

                if (plugin.getRankManager().deleteRank(args[1])) {
                    sender.sendMessage("§aRango eliminado.");
                } else {
                    sender.sendMessage("§cNo existe ese rango.");
                }
                break;

            case "list":

                sender.sendMessage("§a§lRANGOS DISPONIBLES");

                for (Rank rank : plugin.getRankManager().getRanks().values()) {
                    sender.sendMessage(
                            "§8- " + rank.getDisplay()
                            + " §7(ID: " + rank.getId() + ")"
                    );
                }
                break;

            case "info":

                if (args.length < 2) {
                    sender.sendMessage("§cUso: /mr info <id>");
                    return true;
                }

                Rank rank = plugin.getRankManager().getRank(args[1]);

                if (rank == null) {
                    sender.sendMessage("§cRango no encontrado.");
                    return true;
                }

                sender.sendMessage("§a§lINFORMACIÓN DEL RANGO");
                sender.sendMessage("§7Nombre: " + rank.getDisplay());
                sender.sendMessage("§7Prefijo: " + rank.getPrefix());
                sender.sendMessage("§7Sufijo: " + rank.getSuffix());
                sender.sendMessage("§7Prioridad: " + rank.getPriority());
                sender.sendMessage("§7Herencia: " + rank.getParent());
                break;

            case "set":

                if (args.length < 3) {
                    sender.sendMessage("§cUso: /mr set <jugador> <rango>");
                    return true;
                }

                Player target = Bukkit.getPlayerExact(args[1]);

                if (target == null) {
                    sender.sendMessage("§cJugador no encontrado o desconectado.");
                    return true;
                }

                Rank selected = plugin.getRankManager().getRank(args[2]);

                if (selected == null) {
                    sender.sendMessage("§cEse rango no existe.");
                    return true;
                }

                plugin.getPlayerData().setRank(
                        target.getUniqueId(),
                        selected.getId(),
                        0
                );

                sender.sendMessage("§aRango asignado correctamente.");
                target.sendMessage("§aTu rango ahora es: " + selected.getDisplay());
                break;

            default:
                sender.sendMessage("§cComando desconocido. Usa /mr");
                break;
        }

        return true;
    }
}
