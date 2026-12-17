
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== TP3 CHARACTER TEST =====");

        Character defaultCharacter = new Character();

        System.out.println("Default Character:");
        System.out.println(defaultCharacter);

        Character arthur = new Character(
            "Arthur", 10, 150, 30, 60,
            CharacterType.WARRIOR
        );

        Character merlin = new Character(
            "Merlin", 15, 100, 50, 120,
            CharacterType.MAGE
        );

        Character robin = new Character(
            "Robin", 8, 90, 35, 40,
            CharacterType.ARCHER
        );

        System.out.println("\nArthur:");
        System.out.println(arthur);

        System.out.println("\nMerlin:");
        System.out.println(merlin);

        System.out.println("\nIs Arthur alive? " + arthur.isAlive());

        System.out.println("\n===== TP5 MANAGER TEST =====");

        CharacterManager manager = new CharacterManager();

        System.out.println(
            "Add Arthur: " + manager.addCharacter(arthur)
        );

        System.out.println(
            "Add Merlin: " + manager.addCharacter(merlin)
        );

        System.out.println(
            "Add Robin: " + manager.addCharacter(robin)
        );

        // Pengujian nama duplikat
        Character duplicate = new Character(
            "Arthur", 5, 80, 20, 30,
            CharacterType.WARRIOR
        );

        System.out.println(
            "Add duplicate Arthur: " +
            manager.addCharacter(duplicate)
        );

        // Pengujian pencarian
        System.out.println("\nFind Merlin:");
        System.out.println(manager.findByName("Merlin"));

        // Pengujian total
        System.out.println(
            "\nTotal characters: " +
            manager.getTotalCharacters()
        );

        // Pengujian semua karakter
        System.out.println("\nAll characters:");

        for (Character character : manager.getAllCharacters()) {
            System.out.println(character);
        }

        // Pengujian rata-rata level
        System.out.println(
            "\nAverage level: " +
            manager.getAverageLevel()
        );

        // Pengujian pencarian berdasarkan tipe
        System.out.println("\nCharacters with type MAGE:");

        for (Character character :
                manager.findByType(CharacterType.MAGE)) {
            System.out.println(character);
        }

        // Pengujian karakter terkuat
        System.out.println("\nStrongest character:");
        System.out.println(manager.findStrongest());

        // Pengujian defensive copy
        System.out.println("\nDefensive copy test:");

        try {
            manager.getAllCharacters().clear();
        } catch (UnsupportedOperationException e) {
            System.out.println(
                "Defensive copy berhasil: daftar tidak dapat diubah."
            );
        }

        System.out.println(
            "Total after defensive copy test: " +
            manager.getTotalCharacters()
        );

        // Pengujian penghapusan
        System.out.println("\nRemove Robin:");
        System.out.println(manager.removeCharacter("Robin"));

        System.out.println(
            "Total after removal: " +
            manager.getTotalCharacters()
        );

        // Pengujian mana negatif
        System.out.println("\nNegative mana validation:");

        try {
            arthur.setMana(-10);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n===== TEST COMPLETED =====");
    }
}
