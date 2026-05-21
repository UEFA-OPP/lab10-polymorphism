mage.java public class Mage extends Character {
    public Mage(String name, int hp) {
        super(name, hp);
    }

    @Override
    public int attack(Character target) {
        int damage = 15;
        if (target != null) target.takeDamage(damage);
        return damage;
    }

    @Override
    public String describe() {
        return "channels magic";
    }
}