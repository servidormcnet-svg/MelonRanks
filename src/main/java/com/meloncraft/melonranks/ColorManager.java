
package com.meloncraft.melonranks;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.format.TextColor;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ColorManager {

    private static final Pattern HEX =
            Pattern.compile("#([A-Fa-f0-9]{6})");

    public static Component color(String text) {

        if (text == null) {
            return Component.empty();
        }

        return LegacyComponentSerializer
                .legacyAmpersand()
                .deserialize(text.replaceAll(
                        "&#([A-Fa-f0-9]{6})",
                        "§x§$1"
                ));
    }

    public static String gradient(
            String text,
            String startHex,
            String endHex
    ) {

        if (text == null || text.isEmpty()) {
            return "";
        }

        TextColor start = TextColor.fromHexString(startHex);
        TextColor end = TextColor.fromHexString(endHex);

        if (start == null || end == null) {
            return text;
        }

        StringBuilder result = new StringBuilder();

        int length = text.length();

        for (int i = 0; i < length; i++) {

            double ratio = length <= 1
                    ? 0
                    : (double) i / (length - 1);

            int red = (int) (start.red()
                    + (end.red() - start.red()) * ratio);

            int green = (int) (start.green()
                    + (end.green() - start.green()) * ratio);

            int blue = (int) (start.blue()
                    + (end.blue() - start.blue()) * ratio);

            String hex = String.format(
                    "#%02X%02X%02X",
                    red, green, blue
            );

            result.append("&#").append(hex)
                    .append(text.charAt(i));
        }

        return result.toString();
    }
}
