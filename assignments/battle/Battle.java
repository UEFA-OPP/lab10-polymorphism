import java.lang.reflect.Method;

public class Battle {

    // 🟢 Core: Бүх баатрууд нэг дайсан руу довтлох
    public static int partyAttack(Character[] party, Character enemy) {
        int totalDamage = 0;
        for (Character member : party) {
            totalDamage += member.attack(enemy);
        }
        return totalDamage;
    }

    // 🟡 Stretch: Баатруудын тайлбарыг нэгтгэх
    public static String describeParty(Character[] party) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < party.length; i++) {
            try {
                // Polymorphism-оор describe() дуудах
                Method m = party[i].getClass().getMethod("describe");
                result.append((String) m.invoke(party[i]));
            } catch (Exception e) {
                result.append("is a fighter");
            }
            if (i < party.length - 1) {
                result.append(" | ");
            }
        }
        return result.toString();
    }

    // 🔴 Bonus: Массив доторх Mage-үүдийг тоолох
    public static int countMages(Character[] party) {
        int count = 0;
        for (Character c : party) {
            if (c instanceof Mage) { // instanceof ашиглан шалгах
                count++;
            }
        }
        return count;
    }
}