public class Character {
    protected String name;
    protected int hp;

    public Character(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    // Default attack: 10 damage
    public int attack(Character target) {
        int damage = 10;
        target.takeDamage(damage);
        return damage;
    }

    // Stretch хэсэгт хэрэгтэй тайлбар функц
    public String describe() {
        return "is a basic character";
    }

    public void takeDamage(int amount) {
        this.hp = Math.max(0, this.hp - amount);
    }

    public int getHp() { return hp; }
    public String getName() { return name; }
}