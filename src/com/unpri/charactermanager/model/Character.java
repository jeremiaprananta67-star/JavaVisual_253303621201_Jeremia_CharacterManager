package com.unpri.charactermanager.model;

<<<<<<< HEAD
import java.util.Objects;

=======
>>>>>>> origin/sprint-2-theming
/**
 * Merepresentasikan satu karakter dalam aplikasi Character Manager.
 * Menerapkan prinsip Encapsulation: semua atribut private,
 * akses hanya melalui getter/setter.
 */
public class Character {

<<<<<<< HEAD
    private static int totalCharacterCreated;

=======
>>>>>>> origin/sprint-2-theming
    // ===== ATRIBUT (private — tidak bisa diakses langsung dari luar class) =====
    private int id;
    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attackPower;
    private int mana;

    // ===== CONSTRUCTOR 1: untuk membuat karakter BARU =====
    // Dipakai saat user membuat karakter dari form (belum punya id dari database)
    public Character(String name, CharacterType type, int level) {
<<<<<<< HEAD
        totalCharacterCreated++;
        this.name = name; // "this" merujuk ke atribut milik object ini
        this.type = type;
        this.level = level;
        this.hitPoints = calculateBaseHP(); // HP dihitung otomatis dari level
=======
        this.name = name;              // "this" merujuk ke atribut milik object ini
        this.type = type;
        this.level = level;
        this.hitPoints = calculateBaseHP();      // HP dihitung otomatis dari level
>>>>>>> origin/sprint-2-theming
        this.attackPower = calculateBaseAttack(); // Attack dihitung otomatis dari level
    }

    // ===== CONSTRUCTOR 2: untuk MEMUAT karakter dari database =====
    // Dipakai saat data sudah ada (id dan statistik sudah final dari DB)
    public Character(int id, String name, CharacterType type, int level, int hitPoints, int attackPower) {
<<<<<<< HEAD
        totalCharacterCreated++;
=======
>>>>>>> origin/sprint-2-theming
        this.id = id;
        this.name = name;
        this.type = type;
        this.level = level;
        this.hitPoints = hitPoints;
        this.attackPower = attackPower;
    }

<<<<<<< HEAD
    public static int getTotalCharacterCreated() {
        return totalCharacterCreated;
    }

    // ===== HELPER PRIVATE: hanya dipakai internal class ini =====
    private int calculateBaseHP() {
        return 100 + (level * 10); // contoh: level 5 → HP = 150
    }

    private int calculateBaseAttack() {
        return 10 + (level * 5); // contoh: level 5 → Attack = 35
=======
    // ===== HELPER PRIVATE: hanya dipakai internal class ini =====
    private int calculateBaseHP() {
        return 100 + (level * 10);   // contoh: level 5 → HP = 150
    }

    private int calculateBaseAttack() {
        return 10 + (level * 5);     // contoh: level 5 → Attack = 35
>>>>>>> origin/sprint-2-theming
    }

    // ===== GETTER: cara AMAN membaca nilai atribut private dari luar =====
    public int getId() { return id; }
    public String getName() { return name; }
    public CharacterType getType() { return type; }
    public int getLevel() { return level; }
    public int getHitPoints() { return hitPoints; }
    public int getAttackPower() { return attackPower; }
    public int getMana() { return mana; }

<<<<<<< HEAD
    public void setMana(int mana) {
        if (mana < 0) {
            throw new IllegalArgumentException("Mana tidak boleh negatif");
        }
        this.mana = mana;
    }

=======
>>>>>>> origin/sprint-2-theming
    public boolean isAlive() {
        return hitPoints > 0;
    }

    // ===== SETTER: cara AMAN mengubah atribut, dengan VALIDASI =====
    public void setId(int id) {
        this.id = id;
    }

<<<<<<< HEAD
    public void setLevel(int level) {
        if (level < 1) { // validasi: level tidak boleh kurang dari 1
            throw new IllegalArgumentException("Level minimal adalah 1");
        }
        this.level = level;
        this.hitPoints = calculateBaseHP(); // statistik dihitung ULANG setiap level berubah
=======
    public void setName(String name) {
        this.name = name;
    }

    public void setType(CharacterType type) {
        this.type = type;
    }

    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    public void setMana(int mana) {
        if (mana < 0) {
            throw new IllegalArgumentException("Mana tidak boleh negatif");
        }
        this.mana = mana;
    }

    public void setLevel(int level) {
        if (level < 1) {                       // validasi: level tidak boleh kurang dari 1
            throw new IllegalArgumentException("Level minimal adalah 1");
        }
        this.level = level;
        this.hitPoints = calculateBaseHP();      // statistik dihitung ULANG setiap level berubah
>>>>>>> origin/sprint-2-theming
        this.attackPower = calculateBaseAttack();
    }

    // ===== toString(): representasi teks object, berguna untuk debugging =====
    @Override
    public String toString() {
        return "Character{id=" + id +
               ", name='" + name + '\'' +
               ", type=" + type +
               ", level=" + level +
               ", hp=" + hitPoints +
<<<<<<< HEAD
               ", mana=" + mana +
               ", atk=" + attackPower + '}';
    }

    // ===== equals(): membandingkan ISI DATA, bukan alamat memori =====
    // Dua Character dianggap sama jika namanya identik (case-sensitive).
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Character)) return false;
        Character other = (Character) obj;
        return Objects.equals(this.name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
=======
               ", atk=" + attackPower +
               ", mana=" + mana + '}';
>>>>>>> origin/sprint-2-theming
    }
}