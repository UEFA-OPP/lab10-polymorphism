rogue.java public class Rogue extends Character {
    public Rogue(String name, int hp) {
        super(name, hp);
    }

    @Override
    public int attack(Character target) {
        int damage = 25;
        if (target != null) target.takeDamage(damage);
        return damage;
    }

    @Override
    public String describe() {
        return "sneaks in shadow";
    }
}