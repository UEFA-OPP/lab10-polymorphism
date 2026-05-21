
public class Enemy extends Character {

    public Enemy(String name, int hp) {
        super(name, hp);
    }

    @Override
    public int attack(Character target) {
        target.takeDamage(12);
        return 12;
    }

    @Override
    public void takeDamage(int amount) {
        super.takeDamage(amount);
        System.out.println(name + " roars!");
    }
}