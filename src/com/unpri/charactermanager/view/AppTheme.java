
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;

import javax.swing.BorderFactory;
import javax.swing.border.Border;
import java.awt.Color;
import java.awt.Font;

public final class AppTheme {

    private AppTheme() {
    }

    // Colors
    public static final Color BACKGROUND =
            new Color(245, 247, 250);

    public static final Color CARD_BACKGROUND =
            Color.WHITE;

    public static final Color TEXT_PRIMARY =
            new Color(35, 42, 52);

    public static final Color TEXT_SECONDARY =
            new Color(105, 115, 125);

    public static final Color GOLD =
            new Color(212, 160, 23);

    // Role colors
    public static final Color WARRIOR_COLOR =
            new Color(220, 95, 80);

    public static final Color MAGE_COLOR =
            new Color(120, 95, 200);

    public static final Color ARCHER_COLOR =
            new Color(55, 155, 105);

    // Fonts
    public static final Font TITLE_FONT =
            new Font(Font.SANS_SERIF, Font.BOLD, 24);

    public static final Font BODY_FONT =
            new Font(Font.SANS_SERIF, Font.PLAIN, 14);

    public static final Font LABEL_FONT =
            new Font(Font.MONOSPACED, Font.BOLD, 14);

    // Borders
    public static final Border CARD_BORDER =
            BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            new Color(220, 225, 230)
                    ),
                    BorderFactory.createEmptyBorder(
                            12, 14, 12, 14
                    )
            );

    public static final Border PANEL_BORDER =
            BorderFactory.createEmptyBorder(
                    18, 18, 18, 18
            );

    public static Color colorFor(CharacterType type) {

        if (type == null) {
            return TEXT_SECONDARY;
        }

        switch (type) {
            case WARRIOR:
                return WARRIOR_COLOR;

            case MAGE:
                return MAGE_COLOR;

            case ARCHER:
                return ARCHER_COLOR;

            default:
                return TEXT_SECONDARY;
        }
    }
}
