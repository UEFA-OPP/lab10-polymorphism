public class Battle {

    // 🟢 Core: Багийн гишүүд бүгд дараалж довтолно
    public static int partyAttack(Character[] party, Character enemy) {
        int totalDamage = 0;
        for (Character member : party) {
            // Polymorphism: member-ийн төрлөөс хамаарч өөр өөр attack дуудагдана
            totalDamage += member.attack(enemy);
        }
        return totalDamage;
    }

    // 🟡 Stretch: Багийн гишүүдийн тайлбарыг холбож харуулна
    public static String describeParty(Character[] party) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < party.length; i++) {
            sb.append(party[i].describe());
            if (i < party.length - 1) {
                sb.append(" | ");
            }
        }
        return sb.toString();
    }

    // 🔴 Bonus: Хэдэн Mage байгааг тоолно (instanceof)
    public static int countMages(Character[] party) {
        int count = 0;
        for (Character c : party) {
            if (c instanceof Mage) {
                count++;
            }
        }
        return count;
    }
}