public final class Rogue extends Character {
    public Rogue(String name, int hp) {
        super(name, hp);
    }

    @Override
    public int attack(Character target) {
        target.takeDamage(25); // Critical strike!
        return 25;
    }

    public String describe() {
        return "sneaks in shadow";
    }
}