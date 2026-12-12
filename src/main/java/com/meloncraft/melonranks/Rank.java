
package com.meloncraft.melonranks;

import java.util.LinkedHashSet;
import java.util.Set;

public class Rank {

    private final String id;
    private String display;
    private String prefix;
    private String suffix;
    private String color;
    private String parent;
    private int priority;

    private final Set<String> permissions =
            new LinkedHashSet<>();

    public Rank(String id) {
        this.id = id;
        this.parent = "";
    }

    public String getId() {
        return id;
    }

    public String getDisplay() {
        return display;
    }

    public void setDisplay(String display) {
        this.display = display;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public String getSuffix() {
        return suffix;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getParent() {
        return parent;
    }

    public void setParent(String parent) {
        this.parent = parent;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public Set<String> getPermissions() {
        return permissions;
    }
}
