
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.List;

public class MainWindow extends JFrame {

    private static final int HIGH_LEVEL_LIMIT = 5;

    private final CharacterManager characterManager;
    private final JPanel characterPanel;

    public MainWindow(CharacterManager characterManager) {

        this.characterManager = characterManager;

        setTitle("Character Manager v0.4");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(AppTheme.BACKGROUND);
        mainPanel.setBorder(AppTheme.PANEL_BORDER);

        // Title
        JLabel titleLabel = new JLabel(
                "CHARACTER MANAGER",
                SwingConstants.CENTER
        );

        titleLabel.setFont(AppTheme.TITLE_FONT);
        titleLabel.setForeground(AppTheme.TEXT_PRIMARY);

        // Character cards
        characterPanel = new JPanel(
                new GridLayout(0, 2, 12, 12)
        );

        characterPanel.setBackground(AppTheme.BACKGROUND);

        // Make content larger than viewport
        characterPanel.setPreferredSize(
                new Dimension(760, 520)
        );

        // Scroll pane
        JScrollPane scrollPane = new JScrollPane(
                characterPanel,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setPreferredSize(
                new Dimension(470, 390)
        );

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder()
        );

        scrollPane.getViewport().setBackground(
                AppTheme.BACKGROUND
        );

        scrollPane.getVerticalScrollBar()
                .setUnitIncrement(16);

        scrollPane.getHorizontalScrollBar()
                .setUnitIncrement(16);

        // Statistics
        JPanel statisticsPanel = new JPanel(
                new GridLayout(1, 2, 12, 12)
        );

        statisticsPanel.setBackground(AppTheme.BACKGROUND);

        JLabel totalLabel = new JLabel(
                "Total Karakter: "
                        + characterManager.getAllCharacters().size(),
                SwingConstants.CENTER
        );

        totalLabel.setFont(AppTheme.BODY_FONT);
        totalLabel.setForeground(AppTheme.TEXT_PRIMARY);
        totalLabel.setOpaque(true);
        totalLabel.setBackground(AppTheme.CARD_BACKGROUND);
        totalLabel.setBorder(AppTheme.CARD_BORDER);

        JLabel averageLabel = new JLabel(
                String.format(
                        "Rata-rata Level: %.2f",
                        characterManager.getAverageLevel()
                ),
                SwingConstants.CENTER
        );

        averageLabel.setFont(AppTheme.BODY_FONT);
        averageLabel.setForeground(AppTheme.TEXT_PRIMARY);
        averageLabel.setOpaque(true);
        averageLabel.setBackground(AppTheme.CARD_BACKGROUND);
        averageLabel.setBorder(AppTheme.CARD_BORDER);

        statisticsPanel.add(totalLabel);
        statisticsPanel.add(averageLabel);

        // Main layout
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(statisticsPanel, BorderLayout.SOUTH);

        add(mainPanel);

        displayCharacters();

        pack();
        setLocationRelativeTo(null);
    }

    private void displayCharacters() {

        List<Character> characters =
                characterManager.getAllCharacters();

        for (Character character : characters) {

            JPanel card = new JPanel(
                    new GridLayout(0, 1, 5, 5)
            );

            card.setOpaque(true);
            card.setBackground(AppTheme.CARD_BACKGROUND);

            card.setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createMatteBorder(
                                    0, 5, 0, 0,
                                    AppTheme.colorFor(
                                            character.getType()
                                    )
                            ),
                            AppTheme.CARD_BORDER
                    )
            );

            JLabel nameLabel = new JLabel(
                    character.getName()
            );

            nameLabel.setFont(AppTheme.LABEL_FONT);
            nameLabel.setForeground(AppTheme.TEXT_PRIMARY);

            JLabel roleLabel = new JLabel(
                    "Role: " + character.getType()
            );

            roleLabel.setFont(AppTheme.BODY_FONT);
            roleLabel.setForeground(
                    AppTheme.colorFor(character.getType())
            );

            JLabel levelLabel = new JLabel(
                    "Level: " + character.getLevel()
            );

            if (character.getLevel() >= HIGH_LEVEL_LIMIT) {

                levelLabel.setFont(
                        AppTheme.LABEL_FONT.deriveFont(
                                AppTheme.LABEL_FONT.getSize2D() + 2.0f
                        )
                );

                levelLabel.setForeground(AppTheme.GOLD);

            } else {

                levelLabel.setFont(AppTheme.BODY_FONT);
                levelLabel.setForeground(
                        AppTheme.TEXT_SECONDARY
                );
            }

            // Additional property 1: Tooltip
            card.setToolTipText(
                    character.getName()
                            + " | HP: " + character.getHitPoints()
                            + " | ATK: " + character.getAttack()
                            + " | Mana: " + character.getMana()
            );

            // Additional property 2: Role-based border
            card.add(nameLabel);
            card.add(roleLabel);
            card.add(levelLabel);

            characterPanel.add(card);
        }
    }
}
