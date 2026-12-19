
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

public final class AppTheme {

    private AppTheme() {
    }

    // Colors
    public static final Color BACKGROUND =
            new Color(245, 247, 250);

    public static final Color CARD_BACKGROUND =
            Color.WHITE;

    public static final Color TEXT_PRIMARY =
            new Color(45, 55, 65);

    public static final Color TEXT_SECONDARY =
            new Color(110, 120, 130);

    public static final Color GOLD =
            new Color(205, 160, 35);

    public static final Color BORDER_COLOR =
            new Color(220, 225, 230);

    public static final Color WARRIOR_COLOR =
            new Color(210, 95, 80);

    public static final Color MAGE_COLOR =
            new Color(125, 100, 190);

    public static final Color ARCHER_COLOR =
            new Color(55, 155, 115);

    // Fonts
    public static final Font TITLE_FONT =
            new Font(Font.SANS_SERIF, Font.BOLD, 27);

    public static final Font LABEL_FONT =
            new Font(Font.MONOSPACED, Font.BOLD, 16);

    public static final Font BODY_FONT =
            new Font(Font.SANS_SERIF, Font.PLAIN, 14);

    // Borders
    public static final Border PANEL_BORDER =
            BorderFactory.createEmptyBorder(15, 15, 15, 15);

    public static final Border CARD_BORDER =
            BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER_COLOR),
                    BorderFactory.createEmptyBorder(12, 12, 12, 12)
            );

    public static final Border SECTION_BORDER =
            BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER_COLOR),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
            );

    // Role color mapping
    public static Color colorFor(CharacterType type) {

        if (type == null) {
            return TEXT_SECONDARY;
        }

        String role = type.name();

        switch (role) {
            case "WARRIOR":
                return WARRIOR_COLOR;

            case "MAGE":
                return MAGE_COLOR;

            case "ARCHER":
                return ARCHER_COLOR;

            default:
                return TEXT_SECONDARY;
        }
    }
}
