
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.MainWindow;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            CharacterManager characterManager =
                    new CharacterManager();

            characterManager.addCharacter(
                    new Character(
                            "Arthur", 20, 200, 50, 100,
                            CharacterType.WARRIOR
                    )
            );

            characterManager.addCharacter(
                    new Character(
                            "Merlin", 15, 120, 70, 200,
                            CharacterType.MAGE
                    )
            );

            characterManager.addCharacter(
                    new Character(
                            "Robin", 3, 100, 40, 80,
                            CharacterType.ARCHER
                    )
            );

            characterManager.addCharacter(
                    new Character(
                            "Luna", 22, 180, 60, 150,
                            CharacterType.MAGE
                    )
            );

            characterManager.addCharacter(
                    new Character(
                            "Arjuna", 25, 250, 85, 120,
                            CharacterType.WARRIOR
                    )
            );

            characterManager.addCharacter(
                    new Character(
                            "Raven", 4, 110, 55, 90,
                            CharacterType.ARCHER
                    )
            );

            MainWindow mainWindow =
                    new MainWindow(characterManager);

            mainWindow.setVisible(true);
        });
    }
}
