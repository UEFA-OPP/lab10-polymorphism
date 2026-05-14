

import java.util.ArrayList;
import java.util.List;

public class Battle {

    // 🟢 Core: Баатрууд бүгд enemy руу дайрна
    public static int partyAttack(Character[] party, Character enemy) {
        int totalDamage = 0;
        for (Character c : party) {
            // c нь Character төрөлтэй ч runtime дээр Warrior, Mage, Rogue-ийн
            // override хийсэн attack() дуудагдана (Dynamic Binding)
            totalDamage += c.attack(enemy);
        }
        return totalDamage;
    }

    // 🟡 Stretch: Баатруудын тайлбарыг нэгтгэнэ
    public static String describeParty(Character[] party) {
        List<String> descriptions = new ArrayList<>();
        for (Character c : party) {
            if (c instanceof Warrior) descriptions.add(((Warrior) c).describe());
            else if (c instanceof Mage) descriptions.add(((Mage) c).describe());
            else if (c instanceof Rogue) descriptions.add(((Rogue) c).describe());
        }
        return String.join(" | ", descriptions);
    }

    // 🔴 Bonus: instanceof pattern matching ашиглан Mage тоолох
    public static int countMages(Character[] party) {
        int count = 0;
        for (Character c : party) {
            // Java 16+ Pattern Matching
            if (c instanceof Mage m) {
                count++;
            }
        }
        return count;
    }
}