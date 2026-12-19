
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.MainWindow;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            CharacterManager manager =
                    new CharacterManager();

            manager.addCharacter(
                    new Character(
                            "Arthur", 20, 200, 50, 100,
                            CharacterType.WARRIOR
                    )
            );

            manager.addCharacter(
                    new Character(
                            "Merlin", 15, 120, 70, 200,
                            CharacterType.MAGE
                    )
            );

            manager.addCharacter(
                    new Character(
                            "Robin", 3, 100, 40, 80,
                            CharacterType.ARCHER
                    )
            );

            manager.addCharacter(
                    new Character(
                            "Luna", 22, 180, 60, 150,
                            CharacterType.MAGE
                    )
            );

            manager.addCharacter(
                    new Character(
                            "Arjuna", 25, 250, 85, 120,
                            CharacterType.WARRIOR
                    )
            );

            manager.addCharacter(
                    new Character(
                            "Raven", 4, 110, 55, 90,
                            CharacterType.ARCHER
                    )
            );

            manager.addCharacter(
                    new Character(
                            "Diana", 8, 160, 65, 100,
                            CharacterType.ARCHER
                    )
            );

            manager.addCharacter(
                    new Character(
                            "Thor", 12, 300, 90, 80,
                            CharacterType.WARRIOR
                    )
            );

            MainWindow window = new MainWindow(manager);

            window.setVisible(true);
        });
    }
}
