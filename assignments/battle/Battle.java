public class Battle {

    public static int partyAttack(Character[] party, Character enemy) {
        if (party == null || enemy == null) return 0;

        int total = 0;
        for (Character c : party) {
            if (c != null) {
                total += c.attack(enemy);
            }
        }
        return total;
    }

    // 🟢 ЭНЭ METHOD CLASS ДУНД БАЙХ ЁСТОЙ
    public static String describeParty(Character[] party) {
        if (party == null || party.length == 0) return "";

        StringBuilder sb = new StringBuilder();
        boolean first = true;

        for (Character c : party) {
            if (c == null) continue;

            if (!first) sb.append(" | ");

            if (c instanceof Warrior) {
                sb.append(((Warrior) c).describe());
            } else if (c instanceof Mage) {
                sb.append(((Mage) c).describe());
            } else if (c instanceof Rogue) {
                sb.append(((Rogue) c).describe());
            } else {
                sb.append("unknown");
            }

            first = false;
        }

        return sb.toString();
    }

    public static int countMages(Character[] party) {
        if (party == null) return 0;

        int count = 0;
        for (Character c : party) {
            if (c instanceof Mage) {
                count++;
            }
        }
        return count;
    }
}