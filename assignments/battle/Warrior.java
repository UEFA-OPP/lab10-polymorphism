public class Warrior extends Character {

    /**
     * Warrior constructor
     * @param name character name
     * @param hp health points
     */
    public Warrior(String name, int hp) {
        super(name, hp);
    }

    /**
     * Attack enemy with sword
     * @param target enemy character
     * @return damage dealt
     */
    @Override
    public int attack(Character target) {
        int damage = 20;
        target.takeDamage(damage);
        return damage;
    }

    /**
     * Describe warrior role
     * @return description string
     */
    public String describe() {
        return "wields a sword";
    }
}