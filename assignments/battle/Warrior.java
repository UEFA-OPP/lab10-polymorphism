public class Warrior extends Character {

    public Warrior(String name,  int hp)   {
          super(name, hp);
    }
    @Override
    public int attack(Character target)  {
         target.takeDamage(20);
        return 20;
    }

    public String describe()  {
          return "wields a sword";
    }
}
