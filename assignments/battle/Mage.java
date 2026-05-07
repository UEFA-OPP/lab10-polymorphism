public class Mage extends Character {
    public Mage(String name, int hp) {
        super(name, hp);
    }

    @Override
    public int attack(Character target) {
        target.takeDamage(15); // Тест дээр 15 хохирол хүлээж байна
        return 15;
    }

    public String describe() {
        return "channels magic";
    }
}