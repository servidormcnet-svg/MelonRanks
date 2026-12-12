
package com.meloncraft.melonranks;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ColorManager {

    private static final Pattern HEX =
            Pattern.compile("&#([A-Fa-f0-9]{6})");

    private static final LegacyComponentSerializer SERIALIZER =
            LegacyComponentSerializer.legacySection();

    public static Component color(String text) {

        if (text == null) {
            return Component.empty();
        }

        Matcher matcher = HEX.matcher(text);
        StringBuffer result = new StringBuffer();

        while (matcher.find()) {
            String hex = matcher.group(1);
            StringBuilder code = new StringBuilder("§x");

            for (char c : hex.toCharArray()) {
                code.append('§').append(c);
            }

            matcher.appendReplacement(
                    result,
                    Matcher.quoteReplacement(code.toString())
            );
        }

        matcher.appendTail(result);

        return SERIALIZER.deserialize(
                result.toString().replace('&', '§')
        );
    }

    public static String gradient(
            String text,
            String startHex,
            String endHex
    ) {

        if (text == null || text.isEmpty()) {
            return "";
        }

        int start = Integer.parseInt(
                startHex.replace("#", ""), 16
        );

        int end = Integer.parseInt(
                endHex.replace("#", ""), 16
        );

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {

            double ratio = text.length() == 1
                    ? 0
                    : (double) i / (text.length() - 1);

            int r = (int) (
                    ((start >> 16) & 255) +
                    (((end >> 16) & 255) -
                    ((start >> 16) & 255)) * ratio
            );

            int g = (int) (
                    ((start >> 8) & 255) +
                    (((end >> 8) & 255) -
                    ((start >> 8) & 255)) * ratio
            );

            int b = (int) (
                    (start & 255) +
                    ((end & 255) -
                    (start & 255)) * ratio
            );

            result.append(String.format(
                    "&#%02X%02X%02X",
                    r, g, b
            ));

            result.append(text.charAt(i));
        }

        return result.toString();
    }
}
