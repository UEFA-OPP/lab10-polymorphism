strategiccharacter.java public class StrategicCharacter extends Character {
    private AttackStrategy strategy;

    public StrategicCharacter(String name, int hp) {
        super(name, hp);
    }

    public void setStrategy(AttackStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public int attack(Character target) {
        if (target == null) return 0;
        // Стратеги байвал түүнийг ашиглана, байхгүй бол суурь 10 damage
        int damage = (strategy != null) ? strategy.calculateDamage(target) : 10;
        target.takeDamage(damage);
        return damage;
    }
}