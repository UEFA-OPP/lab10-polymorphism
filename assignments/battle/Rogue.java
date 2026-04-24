public class Rogue extends Character {

    /**
     * Rogue constructor
     * @param name character name
     * @param hp health points
     */
    public Rogue(String name, int hp) {
        super(name, hp);
    }

    /**
     * Sneak attack enemy
     * @param target enemy
     * @return damage dealt
     */
    @Override
    public int attack(Character target) {
        int damage = 25;
        target.takeDamage(damage);
        return damage;
    }

    public String describe() {
        return "sneaks in shadow";
    }
}