public class Warrior extends Character {
    public Warrior(String name, int hp) {
        super(name, hp);
    }

    @Override
    public int attack(Character target) {
        target.takeDamage(20); // Тест дээр 20 хохирол хүлээж байна
        return 20;
    }

    // Stretch даалгавар: describe() нэмэх
    public String describe() {
        return "wields a sword";
    }
}