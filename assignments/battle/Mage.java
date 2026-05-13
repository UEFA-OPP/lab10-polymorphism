

public class Mage extends Character {
    public Mage(String name, int hp) {
        super(name, hp);
    }

    @Override
    public int attack(Character target) {
        int damage = 15; // Mage 15 damage учруулна
        target.takeDamage(damage);
        return damage;
    }

    // 🟡 Stretch хэсэгт зориулж энд нэмэв
    public String describe() {
        return "channels magic";
    }
}