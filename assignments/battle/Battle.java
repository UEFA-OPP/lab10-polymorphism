package assignments.battle;

import assignments.battle.Character;
import java.lang.reflect.Method;

public class Battle {

    public static int partyAttack(Character[] party, Character enemy) {
        int totalDamage = 0;
        for (Character member : party) {
            if (member != null) {
                totalDamage += member.attack(enemy);
            }
        }
        return totalDamage;
    }

    public static String describeParty(Character[] party) {
        StringBuilder sb = new StringBuilder();
        boolean first = true;

        for (Character member : party) {
            if (member == null) continue;
            try {
                Method method = member.getClass().getMethod("describe");
                String description = (String) method.invoke(member);

                if (!first) {
                    sb.append(" | ");
                }
                sb.append(description);
                first = false;
            } catch (Exception e) {
                // Ignore
            }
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