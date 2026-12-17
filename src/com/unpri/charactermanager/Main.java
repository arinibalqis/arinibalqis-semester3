
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.MainWindow;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            CharacterManager manager = new CharacterManager();

            manager.addCharacter(new Character(
                    "Amjad", 10, 150, 30, 60,
                    CharacterType.WARRIOR
            ));

            manager.addCharacter(new Character(
                    "RARA", 10, 100, 50, 120,
                    CharacterType.MAGE
            ));

            manager.addCharacter(new Character(
                    "Robi", 8, 90, 35, 40,
                    CharacterType.ARCHER
            ));

            manager.addCharacter(new Character(
                    "Miya", 12, 180, 45, 50,
                    CharacterType.WARRIOR
            ));

            manager.addCharacter(new Character(
                    "Lani", 9, 95, 40, 100,
                    CharacterType.MAGE
            ));

            manager.addCharacter(new Character(
                    "Rapa", 11, 110, 55, 30,
                    CharacterType.ASSASSIN
            ));

            MainWindow window = new MainWindow(manager);
            window.setVisible(true);
        });
    }
}
