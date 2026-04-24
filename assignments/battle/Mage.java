public class Mage extends Character {

    /**
     * Mage constructor
     * @param name character name
     * @param hp health points
     */
    public Mage(String name, int hp) {
        super(name, hp);
    }

    /**
     * Cast magic attack
     * @param target enemy
     * @return damage dealt
     */
    @Override
    public int attack(Character target) {
        int damage = 15;
        target.takeDamage(damage);
        return damage;
    }

    public String describe() {
        return "channels magic";
    }
}