lab10 warrior.java public class Warrior extends Character {
    public Warrior(String name, int hp) {
        super(name, hp);
    }

    @Override
    public int attack(Character target) {
        int damage = 20;
        if (target != null) target.takeDamage(damage);
        return damage;
    }

    @Override
    public String describe() {
        return "wields a sword";
    }
}