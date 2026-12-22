import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Character Manager AP6 ===");

        CharacterManager manager = new CharacterManager();
        manager.addCharacter(new Character("Arjuna", CharacterType.WARRIOR, 5));
        manager.addCharacter(new Character("Merlin", CharacterType.MAGE, 3));
        manager.addCharacter(new Character("Athena", CharacterType.ARCHER, 4));

        System.out.println("\n--- Pengecekan duplikat nama ---");
        manager.addCharacter(new Character("Arjuna", CharacterType.HEALER, 1));
        Character nameCheckOne = new Character("Arjuna", CharacterType.WARRIOR, 5);
        Character nameCheckTwo = new Character("Arjuna", CharacterType.MAGE, 9);
        System.out.println("equals() berdasarkan nama: " + nameCheckOne.equals(nameCheckTwo));

        System.out.println("\n--- Pencarian ---");
        Character found = manager.findByName("Merlin");
        System.out.println(found != null ? "Ditemukan: " + found : "Tidak ditemukan");

        System.out.println("\n--- Penghapusan ---");
        manager.removeCharacter("Athena");
        System.out.println("Total karakter: " + manager.getTotalCharacters());

        System.out.println("\n--- Statistik dan filter ---");
        System.out.println("Rata-rata level: " + manager.getAverageLevel());
        System.out.println("Rata-rata level manager kosong: " + new CharacterManager().getAverageLevel());
        System.out.println("Karakter bertipe WARRIOR: " + manager.findByType(CharacterType.WARRIOR));
        System.out.println("Karakter terkuat: " + manager.findStrongest());

        System.out.println("\n--- Eksperimen reference ---");
        Character a = new Character("Arjuna", CharacterType.WARRIOR, 5);
        Character b = a;
        b.setLevel(8);
        System.out.println("a.getLevel() setelah b diubah: " + a.getLevel());
        System.out.println("a == b: " + (a == b));

        Character original = new Character("Independent", CharacterType.WARRIOR, 5);
        Character independentCopy = new Character("Independent", CharacterType.WARRIOR, 5);
        independentCopy.setLevel(8);
        System.out.println("original tetap level 5: " + (original.getLevel() == 5));
        System.out.println("object baru == object asli: " + (original == independentCopy));

        System.out.println("\n--- Eksperimen getAllCharacters() ---");
        java.util.ArrayList<Character> copy = manager.getAllCharacters();
        copy.clear();
        System.out.println("Ukuran salinan setelah clear: " + copy.size());
        System.out.println("Ukuran manager tetap: " + manager.getTotalCharacters());

        System.out.println("\nTotal object Character yang pernah dibuat: " + Character.getTotalCharacterCreated());
    }
}
