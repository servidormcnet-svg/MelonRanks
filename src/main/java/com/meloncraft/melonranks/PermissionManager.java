package com.meloncraft.melonranks;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.HashSet;

public class PermissionManager {

    private final MelonRanks plugin;

    public PermissionManager(MelonRanks plugin) {
        this.plugin = plugin;
    }

    public Set<String> getPermissions(String rankId) {
        Set<String> permissions = new LinkedHashSet<>();
        collectPermissions(rankId, permissions, new HashSet<>());
        return permissions;
    }

    private void collectPermissions(
            String rankId,
            Set<String> permissions,
            Set<String> visited
    ) {
        if (rankId == null || rankId.isBlank()) {
            return;
        }

        rankId = rankId.toLowerCase();

        // Evita ciclos de herencia.
        if (!visited.add(rankId)) {
            return;
        }

        Rank rank = plugin.getRankManager().getRank(rankId);

        if (rank == null) {
            return;
        }

        permissions.addAll(rank.getPermissions());

        // Cargar primero los permisos del rango padre.
        collectPermissions(rank.getParent(), permissions, visited);
    }

    public boolean hasRankPermission(String rankId, String permission) {
        Set<String> permissions = getPermissions(rankId);

        return permissions.contains("*")
                || permissions.contains(permission)
                || permissions.contains(permission.toLowerCase());
    }
}
