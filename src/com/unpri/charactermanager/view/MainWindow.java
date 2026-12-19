
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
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

    private final CharacterManager characterManager;

    private JPanel characterPanel;

    private JLabel totalLabel;
    private JLabel averageLabel;

    public MainWindow(CharacterManager characterManager) {

        this.characterManager = characterManager;

        setTitle("Character Manager v0.5");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(
                new BorderLayout(12, 12)
        );

        mainPanel.setBackground(AppTheme.BACKGROUND);
        mainPanel.setBorder(AppTheme.PANEL_BORDER);

        // NORTH: Header and statistics
        JPanel headerPanel = createHeaderPanel();

        // CENTER: Character list
        characterPanel = new JPanel(
                new GridLayout(0, 2, 12, 12)
        );

        characterPanel.setBackground(AppTheme.BACKGROUND);

        JPanel characterWrapper = new JPanel(
                new BorderLayout()
        );

        characterWrapper.setBackground(AppTheme.BACKGROUND);

        characterWrapper.add(
                characterPanel,
                BorderLayout.NORTH
        );

        JScrollPane scrollPane = new JScrollPane(
                characterWrapper,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setPreferredSize(
                new Dimension(560, 420)
        );

        scrollPane.getVerticalScrollBar()
                .setUnitIncrement(16);

        scrollPane.getHorizontalScrollBar()
                .setUnitIncrement(16);

        scrollPane.setBorder(AppTheme.SECTION_BORDER);

        // EAST: Role legend
        JPanel legendPanel = createLegendPanel();

        // SOUTH: Status bar
        JPanel statusPanel = createStatusPanel();

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(legendPanel, BorderLayout.EAST);
        mainPanel.add(statusPanel, BorderLayout.SOUTH);

        add(mainPanel);

        displayCharacters();
        updateStatistics();

        pack();

        setMinimumSize(new Dimension(650, 450));
        setLocationRelativeTo(null);
    }

    // Header and statistics panel
    private JPanel createHeaderPanel() {

        JPanel headerPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        headerPanel.setBackground(AppTheme.BACKGROUND);

        JLabel titleLabel = new JLabel(
                "CHARACTER MANAGER",
                SwingConstants.CENTER
        );

        titleLabel.setFont(AppTheme.TITLE_FONT);
        titleLabel.setForeground(AppTheme.TEXT_PRIMARY);

        JPanel statisticsPanel = new JPanel(
                new GridLayout(1, 2, 10, 10)
        );

        statisticsPanel.setBackground(AppTheme.BACKGROUND);

        totalLabel = createStatisticLabel(
                "Total Karakter: 0"
        );

        averageLabel = createStatisticLabel(
                "Rata-rata Level: 0.00"
        );

        statisticsPanel.add(totalLabel);
        statisticsPanel.add(averageLabel);

        headerPanel.add(titleLabel, BorderLayout.NORTH);
        headerPanel.add(statisticsPanel, BorderLayout.SOUTH);

        return headerPanel;
    }

    // Statistic label
    private JLabel createStatisticLabel(String text) {

        JLabel label = new JLabel(
                text,
                SwingConstants.CENTER
        );

        label.setOpaque(true);
        label.setBackground(AppTheme.CARD_BACKGROUND);
        label.setForeground(AppTheme.TEXT_PRIMARY);
        label.setFont(AppTheme.BODY_FONT);
        label.setBorder(AppTheme.CARD_BORDER);

        return label;
    }

    // Role legend
    private JPanel createLegendPanel() {

        JPanel legendPanel = new JPanel();

        legendPanel.setLayout(
                new BoxLayout(
                        legendPanel,
                        BoxLayout.Y_AXIS
                )
        );

        legendPanel.setBackground(AppTheme.CARD_BACKGROUND);
        legendPanel.setBorder(AppTheme.SECTION_BORDER);

        legendPanel.setPreferredSize(
                new Dimension(145, 200)
        );

        JLabel titleLabel = new JLabel("ROLE LEGEND");

        titleLabel.setFont(AppTheme.LABEL_FONT);
        titleLabel.setForeground(AppTheme.TEXT_PRIMARY);
        titleLabel.setAlignmentX(LEFT_ALIGNMENT);

        legendPanel.add(titleLabel);
        legendPanel.add(Box.createVerticalStrut(18));

        for (CharacterType type : CharacterType.values()) {

            JLabel roleLabel = new JLabel(type.name());

            roleLabel.setFont(AppTheme.BODY_FONT);
            roleLabel.setForeground(AppTheme.colorFor(type));
            roleLabel.setAlignmentX(LEFT_ALIGNMENT);

            legendPanel.add(roleLabel);
            legendPanel.add(Box.createVerticalStrut(12));
        }

        legendPanel.add(Box.createVerticalGlue());

        return legendPanel;
    }

    // Status bar
    private JPanel createStatusPanel() {

        JPanel statusPanel = new JPanel(
                new BorderLayout()
        );

        statusPanel.setBackground(AppTheme.CARD_BACKGROUND);
        statusPanel.setBorder(AppTheme.SECTION_BORDER);

        JLabel statusLabel = new JLabel(
                "Character Manager siap digunakan"
        );

        statusLabel.setFont(AppTheme.BODY_FONT);
        statusLabel.setForeground(AppTheme.TEXT_SECONDARY);

        JLabel versionLabel = new JLabel("v0.5");

        versionLabel.setFont(AppTheme.LABEL_FONT);
        versionLabel.setForeground(AppTheme.TEXT_PRIMARY);

        statusPanel.add(statusLabel, BorderLayout.WEST);
        statusPanel.add(versionLabel, BorderLayout.EAST);

        return statusPanel;
    }

    // Display character cards
    private void displayCharacters() {

        characterPanel.removeAll();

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
                                    0,
                                    5,
                                    0,
                                    0,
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
                    "Role: " + character.getType().name()
            );

            roleLabel.setFont(AppTheme.BODY_FONT);
            roleLabel.setForeground(
                    AppTheme.colorFor(character.getType())
            );

            JLabel levelLabel = new JLabel(
                    "Level: " + character.getLevel()
            );

            levelLabel.setFont(AppTheme.BODY_FONT);
            levelLabel.setForeground(AppTheme.TEXT_SECONDARY);

            card.setToolTipText(
                    "HP: " + character.getHitPoints()
                    + " | ATK: " + character.getAttack()
                    + " | Mana: " + character.getMana()
            );

            card.add(nameLabel);
            card.add(roleLabel);
            card.add(levelLabel);

            characterPanel.add(card);
        }

        characterPanel.revalidate();
        characterPanel.repaint();
    }

    // Update statistics
    private void updateStatistics() {

        List<Character> characters =
                characterManager.getAllCharacters();

        int total = characters.size();
        int totalLevel = 0;

        for (Character character : characters) {
            totalLevel += character.getLevel();
        }

        double average = total == 0
                ? 0.0
                : (double) totalLevel / total;

        totalLabel.setText(
                "Total Karakter: " + total
        );

        averageLabel.setText(
                String.format(
                        "Rata-rata Level: %.2f",
                        average
                )
        );
    }
}
