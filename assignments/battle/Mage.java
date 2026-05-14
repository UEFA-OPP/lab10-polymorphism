public class Mage extends Character  {

    public Mage(String name, int hp)  {
           super(name, hp);
    }
    @Override
    public int attack(Character target)   {
          target.takeDamage(15);
         return 15;
    }

    public String describe()  {
         return "channels magic";
    }
}
