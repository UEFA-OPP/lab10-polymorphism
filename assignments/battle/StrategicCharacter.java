
public class StrategicCharacter extends Character {

    private AttackStrategy strategy;

    public StrategicCharacter(String name, int hp) {
        super(name, hp);
    }

    public void setStrategy(AttackStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public int attack(Character target) {
        int damage = 10;

        if (strategy != null) {
            damage = strategy.calculateDamage();
        }

        target.takeDamage(damage);
        return damage;
    }
}