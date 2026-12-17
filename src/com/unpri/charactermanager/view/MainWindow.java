
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {

    private final CharacterManager manager;
    private final JPanel characterPanel;
    private final JLabel totalLabel;
    private final JLabel averageLabel;

    public MainWindow(CharacterManager manager) {
        this.manager = manager;

        setTitle("Character Manager v1.0");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel(
                "CHARACTER MANAGER",
                SwingConstants.CENTER
        );
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        characterPanel = new JPanel(new GridLayout(0, 1, 5, 5));

        JScrollPane scrollPane = new JScrollPane(characterPanel);
        add(scrollPane, BorderLayout.CENTER);

        JPanel statisticsPanel = new JPanel(
                new GridLayout(2, 1, 5, 5)
        );

        totalLabel = new JLabel("", SwingConstants.CENTER);
        averageLabel = new JLabel("", SwingConstants.CENTER);

        statisticsPanel.add(totalLabel);
        statisticsPanel.add(averageLabel);

        add(statisticsPanel, BorderLayout.SOUTH);

        refreshCharacters();
    }

    public void refreshCharacters() {
        characterPanel.removeAll();

        List<Character> characters = manager.getAllCharacters();

        for (Character character : characters) {
            JLabel label = new JLabel(
                    character.getName()
                    + " | Level: " + character.getLevel()
                    + " | Type: " + character.getType()
                    + " | HP: " + character.getHitPoints()
            );

            characterPanel.add(label);
        }

        totalLabel.setText(
                "Total Karakter: " + manager.getTotalCharacters()
        );

        averageLabel.setText(
                String.format(
                        "Rata-rata Level: %.2f",
                        manager.getAverageLevel()
                )
        );

        characterPanel.revalidate();
        characterPanel.repaint();
    }
}
