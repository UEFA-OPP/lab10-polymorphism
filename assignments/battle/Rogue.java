

public class Rogue extends Character {
    public Rogue(String name, int hp) {
        super(name, hp);
    }

    @Override
    public int attack(Character target) {
        int damage = 25; // Rogue 25 damage (Critical) учруулна
        target.takeDamage(damage);
        return damage;
    }

    // 🟡 Stretch хэсэгт зориулж энд нэмэв
    public String describe() {
        return "sneaks in shadow";
    }
}