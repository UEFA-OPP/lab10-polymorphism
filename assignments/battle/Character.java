public class Character {

    protected String name;
    protected int hp;

    public Character(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    // ─────── GETTER ───────
    public int getHp() {
        return hp;
    }

    public String getName() {
        return name;
    }

    // ─────── CORE METHODS ───────
    public void takeDamage(int damage) {
        if (damage <= 0) return;
        hp -= damage;
    }

    public int attack(Character target) {
        return 0;
    }

    public String describe() {
        return "unknown";
    }
}