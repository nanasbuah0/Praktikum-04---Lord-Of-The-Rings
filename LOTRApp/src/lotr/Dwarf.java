package lotr;

// Multilevel inheritance bisa ditunjukkan dari subclass ke subclass
public class Dwarf extends Character implements Fighter {
    public Dwarf(String name) {
        super(name, "Dwarf");
        setPowerLevel(70);
    }

    @Override
    public void fight() {
        System.out.println(getName() + " swings his mighty axe!");
    }
}
