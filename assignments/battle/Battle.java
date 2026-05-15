public class Battle {

    public static int partyAttack(Character[] party, Character enemy) {
        int total = 0;
        for (Character c : party) {
            total += c.attack(enemy);
        }
        return total;
    }

    public static String describeParty(Character[] party) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < party.length; i++) {
            Character c = party[i];
            String desc = "";
            if (c instanceof Warrior w) {
                desc = w.describe();
            } else if (c instanceof Mage m) {
                desc = m.describe();
            } else if (c instanceof Rogue r) {
                desc = r.describe();
            }
            if (i > 0) sb.append(" | ");
            sb.append(desc);
        }
        return sb.toString();
    }

    public static int countMages(Character[] party) {
        int count = 0;
        for (Character c : party) {
            if (c instanceof Mage m) {
                count++;
            }
        }
        return count;
    }
}