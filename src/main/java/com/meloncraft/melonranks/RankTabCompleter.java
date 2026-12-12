
package com.meloncraft.melonranks;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RankTabCompleter implements TabCompleter {

    private final MelonRanks plugin;

    public RankTabCompleter(MelonRanks plugin) {
        this.plugin = plugin;
    }

    @Override
    public List<String> onTabComplete(
            CommandSender sender,
            Command command,
            String alias,
            String[] args
    ) {

        if (!sender.hasPermission("melonranks.admin")) {
            return new ArrayList<>();
        }

        if (args.length == 1) {
            return filter(args[0], Arrays.asList(
                    "create",
                    "delete",
                    "list",
                    "info",
                    "set",
                    "temp",
                    "prefix",
                    "suffix",
                    "color",
                    "parent",
                    "gradient",
                    "permission"
            ));
        }

        if (args.length == 2) {

            switch (args[0].toLowerCase()) {

                case "delete":
                case "info":
                    return rankOptions(args[1]);

                case "set":
                case "temp":
                    return filter(args[1], onlinePlayers());

                case "prefix":
                case "suffix":
                case "color":
                case "parent":
                case "gradient":
                    return rankOptions(args[1]);

                case "permission":
                    return filter(args[1],
                            Arrays.asList("add", "remove"));
            }
        }

        if (args.length == 3) {

            switch (args[0].toLowerCase()) {

                case "set":
                case "temp":
                    return rankOptions(args[2]);

                case "permission":
                    return rankOptions(args[2]);

                case "parent":
                    return filter(args[2],
                            parentOptions());

                case "color":
                    return filter(args[2],
                            Arrays.asList("#35C978", "#FF3333", "#FFD700"));

                case "gradient":
                    return filter(args[2],
                            Arrays.asList("#35C978", "#FF3333", "#FFD700"));
            }
        }

        if (args.length == 4) {

            if (args[0].equalsIgnoreCase("temp")) {
                return filter(args[3],
                        Arrays.asList("30m", "1h", "12h", "1d", "7d", "30d"));
            }

            if (args[0].equalsIgnoreCase("gradient")) {
                return filter(args[3],
                        Arrays.asList("#35C978", "#FF3333", "#FFD700"));
            }

            if (args[0].equalsIgnoreCase("permission")) {
                return filter(args[3],
                        Arrays.asList(
                                "essentials.home",
                                "essentials.fly",
                                "essentials.warp",
                                "meloncraft.vip"
                        ));
            }
        }

        return new ArrayList<>();
    }

    private List<String> rankOptions(String input) {
        return filter(input,
                new ArrayList<>(plugin.getRankManager()
                        .getRanks().keySet()));
    }

    private List<String> onlinePlayers() {
        return plugin.getServer().getOnlinePlayers()
                .stream()
                .map(player -> player.getName())
                .collect(Collectors.toList());
    }

    private List<String> parentOptions() {
        List<String> options = new ArrayList<>(
                plugin.getRankManager().getRanks().keySet()
        );
        options.add("none");
        return options;
    }

    private List<String> filter(String input, List<String> options) {
        return options.stream()
                .filter(option -> option.toLowerCase()
                        .startsWith(input.toLowerCase()))
                .collect(Collectors.toList());
    }
}
