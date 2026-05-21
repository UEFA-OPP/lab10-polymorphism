package assignments.battle;

public class Battle {
    public static int partyAttack(Character[] party, Character enemy) {
        if (party == null || enemy == null) return 0;
        int totalDamage = 0;
        for (Character member : party) {
            if (member != null) {
                totalDamage += member.attack(enemy);
            }
        }
        return totalDamage;
    }

    public static String describeParty(Character[] party) {
        if (party == null || party.length == 0) return "";
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (Character member : party) {
            if (member != null) {
                if (!first) sb.append(" | ");
                sb.append(member.describe());
                first = false;
            }
        }
        return sb.toString();
    }

    public static int countMages(Character[] party) {
        if (party == null) return 0;
        int count = 0;
        for (Character c : party) {
            // Java 16+ Pattern Matching ашигласан нь маш сайн байна
            if (c instanceof Mage m) {
                count++;
            }
        }
        return count;
    }
}