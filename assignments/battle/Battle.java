public class Battle {

    // 🟢 Core (60 оноо)
    public static int partyAttack(Character[] party, Character enemy) {
        int totalDamage = 0;
        for (Character member : party) {
            totalDamage += member.attack(enemy);
        }
        return totalDamage;
    }

    // 🟡 Stretch (30 оноо)
    public static String describeParty(Character[] party) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < party.length; i++) {
            Character member = party[i];
            if (member instanceof Warrior) {
                Warrior w = (Warrior) member;
                result.append(w.describe());
            } else if (member instanceof Mage) {
                Mage m = (Mage) member;
                result.append(m.describe());
            } else if (member instanceof Rogue) {
                Rogue r = (Rogue) member;
                result.append(r.describe());
            }
            
            if (i < party.length - 1) {
                result.append(" | ");
            }
        }
        return result.toString();
    }

    // 🔴 Bonus (10 оноо)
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


