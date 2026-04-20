public class Battle {

    // CORE: polymorphism safe
    public static int partyAttack(Character[] party, Character enemy) {

        if (party == null || enemy == null) {
            return 0;
        }

        int total = 0;

        for (int i = 0; i < party.length; i++) {
            if (party[i] != null) {
                total += party[i].attack(enemy);
            }
        }

        return total;
    }

    // STRETCH: strict-safe formatting
    public static String describeParty(Character[] party) {

        if (party == null || party.length == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < party.length; i++) {

            Character c = party[i];

            if (c == null) {
                continue;
            }

            if (c instanceof Warrior) {
                sb.append(((Warrior) c).describe());
            } else if (c instanceof Mage) {
                sb.append(((Mage) c).describe());
            } else if (c instanceof Rogue) {
                sb.append(((Rogue) c).describe());
            } else {
                sb.append("unknown");
            }

            if (i < party.length - 1) {
                sb.append(" | ");
            }
        }

        return sb.toString();
    }

    // BONUS: null-safe + edge-safe
    public static int countMages(Character[] party) {

        if (party == null) {
            return 0;
        }

        int count = 0;

        for (int i = 0; i < party.length; i++) {
            if (party[i] instanceof Mage) {
                count++;
            }
        }

        return count;
    }
}