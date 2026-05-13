

public class Battle {

    // 1. Core: partyAttack (Энэ нь чиний кодонд байгаа байх)
    public static int partyAttack(Character[] party, Character enemy) {
        int totalDamage = 0;
        for (Character member : party) {
            totalDamage += member.attack(enemy);
        }
        return totalDamage;
    }

    // 2. Stretch: describeParty (Энэ метод байхгүй байгаа тул алдаа заасан)
    public static String describeParty(Character[] party) {
        if (party == null || party.length == 0) return "";

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < party.length; i++) {
            String desc = "";
            if (party[i] instanceof Warrior w) desc = w.describe();
            else if (party[i] instanceof Mage m) desc = m.describe();
            else if (party[i] instanceof Rogue r) desc = r.describe();

            sb.append(desc);
            if (i < party.length - 1) {
                sb.append(" | ");
            }
        }
        return sb.toString();
    }

    // 3. Bonus: countMages (Энэ метод байхгүй байгаа тул алдаа заасан)
    public static int countMages(Character[] party) {
        int count = 0;
        if (party == null) return 0;
        for (Character c : party) {
            if (c instanceof Mage) {
                count++;
            }
        }
        return count;
    }
}