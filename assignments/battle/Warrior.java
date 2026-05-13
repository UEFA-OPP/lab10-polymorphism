

public class Warrior extends Character {
    public Warrior(String name, int hp) {
        super(name, hp);
    }

    @Override
    public int attack(Character target) {
        int damage = 20; // Warrior 20 damage учруулна
        target.takeDamage(damage);
        return damage;
    }

    // 🟡 Stretch хэсэгт зориулж энд нэмэв
    public String describe() {
        return "wields a sword";
    }
}