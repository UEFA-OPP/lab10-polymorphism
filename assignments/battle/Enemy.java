

/**
 * Stretch Task: Enemy class
 * Character-аас удамших ба attack, takeDamage-ийг override хийнэ.
 */
public class Enemy extends Character {

    public Enemy(String name, int hp) {
        super(name, hp);
    }

    @Override
    public int attack(Character target) {
        // Дайсан 12 damage өгдөг
        target.takeDamage(12);
        return 12;
    }

    @Override
    public void takeDamage(int amount) {
        // Эхлээд эцэг классын takeDamage-ийг дуудаж HP-г хасна
        super.takeDamage(amount);
        // Дараа нь архирна (Энэ хэсэг заавал байх ёстой, тест шалгана)
        System.out.println(this.getName() + " roars!");
    }
}