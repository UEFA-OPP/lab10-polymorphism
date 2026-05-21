package assignments.battle;

public class Character {
    protected String name;
    protected int hp;

    public Character(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public int attack(Character target) {
        int damage = 10;
        target.takeDamage(damage);
        return damage;
    }

    public void takeDamage(int amount) {
        this.hp -= amount;
        if (this.hp < 0) {
            this.hp = 0;
        }
    }

    public int getHp() {
        return this.hp;
    }

    public String getName() {
        return this.name;
    }
}