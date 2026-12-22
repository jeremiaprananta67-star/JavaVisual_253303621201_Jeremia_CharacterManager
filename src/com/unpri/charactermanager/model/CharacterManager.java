package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.Objects;

/**
<<<<<<< HEAD
 * Mengelola koleksi Character: tambah, cari, hapus, dan statistik dasar.
 * Menerapkan Composition: CharacterManager "has-a" ArrayList<Character>.
 */
public class CharacterManager {

    private ArrayList<Character> characterList;

    public CharacterManager() {
        this.characterList = new ArrayList<>(); // list kosong saat manager pertama dibuat
    }

    /**
     * Menambahkan karakter baru ke dalam list.
     * Menolak jika sudah ada karakter dengan nama yang sama.
     * @return true jika berhasil ditambahkan, false jika ditolak karena duplikat
     */
    public boolean addCharacter(Character character) {
        if (characterList.contains(character)) {
            System.out.println("Gagal: karakter dengan nama '" + character.getName() + "' sudah ada!");
            return false;
        }
=======
 * Mengelola koleksi karakter dan menyediakan operasi CRUD dasar.
 */
public class CharacterManager {

    private final ArrayList<Character> characterList = new ArrayList<>();

    /**
     * Menambahkan karakter jika belum ada karakter dengan nama yang sama.
     *
     * @param character karakter yang akan ditambahkan
     * @return true jika berhasil ditambahkan, false jika namanya duplikat
     * @throws NullPointerException jika character null
     */
    public boolean addCharacter(Character character) {
        Objects.requireNonNull(character, "Karakter tidak boleh null");
        if (findByName(character.getName()) != null) {
            System.out.println("Gagal: karakter dengan nama '" + character.getName() + "' sudah ada.");
            return false;
        }

>>>>>>> origin/sprint-2-theming
        characterList.add(character);
        System.out.println("Karakter '" + character.getName() + "' berhasil ditambahkan.");
        return true;
    }

<<<<<<< HEAD
=======
    /**
     * Mencari karakter berdasarkan nama secara case-sensitive.
     *
     * @param name nama yang dicari
     * @return karakter yang cocok, atau null jika tidak ditemukan
     */
>>>>>>> origin/sprint-2-theming
    public Character findByName(String name) {
        for (Character character : characterList) {
            if (Objects.equals(character.getName(), name)) {
                return character;
            }
        }
        return null;
    }

<<<<<<< HEAD
    public boolean removeCharacter(String name) {
        Character character = findByName(name);
        if (character == null) {
            System.out.println("Gagal: karakter dengan nama '" + name + "' tidak ditemukan.");
            return false;
        }
        characterList.remove(character);
        System.out.println("Karakter '" + name + "' berhasil dihapus.");
        return true;
    }

=======
    /**
     * Menghapus karakter berdasarkan nama.
     *
     * @param name nama karakter yang akan dihapus
     * @return true jika karakter ditemukan dan dihapus, false jika tidak ditemukan
     */
    public boolean removeCharacter(String name) {
        Character target = findByName(name);
        if (target == null) {
            return false;
        }
        return characterList.remove(target);
    }

    /**
     * Mengembalikan jumlah karakter yang tersimpan.
     *
     * @return jumlah karakter
     */
>>>>>>> origin/sprint-2-theming
    public int getTotalCharacters() {
        return characterList.size();
    }

<<<<<<< HEAD
    public double getAverageLevel() {
        if (characterList.isEmpty()) {
            return 0.0;
        }

        double totalLevels = 0.0;
        for (Character character : characterList) {
            totalLevels += character.getLevel();
        }
        return totalLevels / characterList.size();
    }

    public ArrayList<Character> findByType(CharacterType type) {
        ArrayList<Character> matches = new ArrayList<>();
        for (Character character : characterList) {
            if (character.getType() == type) {
                matches.add(character);
            }
        }
        return matches;
    }

    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characterList);
    }

    /**
     * Mengembalikan karakter dengan attackPower terbesar.
     * Method tidak mengekspos ArrayList internal dan mengembalikan null
     * jika manager tidak memiliki karakter.
     *
     * @return karakter terkuat berdasarkan attackPower, atau null jika kosong
     */
    public Character findStrongest() {
        if (characterList.isEmpty()) {
            return null;
        }

        Character strongest = characterList.get(0);
        for (Character character : characterList) {
            if (character.getAttackPower() > strongest.getAttackPower()) {
                strongest = character;
            }
        }
        return strongest;
    }
}
=======
    /**
     * Menghitung rata-rata level karakter yang dikelola.
     *
     * @return rata-rata level, atau 0 jika belum ada karakter
     */
    public double getAverageLevel() {
        if (characterList.isEmpty()) {
            return 0;
        }

        int totalLevel = 0;
        for (Character character : characterList) {
            totalLevel += character.getLevel();
        }
        return (double) totalLevel / characterList.size();
    }

    /**
     * Mengembalikan karakter yang memiliki tipe tertentu.
     *
     * @param type tipe karakter yang dicari
     * @return list baru berisi semua karakter dengan tipe tersebut
     */
    public ArrayList<Character> findByType(CharacterType type) {
        ArrayList<Character> matchingCharacters = new ArrayList<>();
        for (Character character : characterList) {
            if (character.getType() == type) {
                matchingCharacters.add(character);
            }
        }
        return matchingCharacters;
    }

    /**
     * Menghitung karakter dengan tipe tertentu tanpa mengekspos list internal.
     *
     * @param type tipe karakter yang dihitung
     * @return jumlah karakter dengan tipe tersebut
     */
    public int countByType(CharacterType type) {
        int count = 0;
        for (Character character : characterList) {
            if (character.getType() == type) {
                count++;
            }
        }
        return count;
    }

    /**
     * Mengembalikan salinan list agar pemanggil tidak dapat mengubah struktur
     * koleksi internal secara langsung.
     *
     * @return salinan list karakter
     */
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characterList);
    }
}
>>>>>>> origin/sprint-2-theming
