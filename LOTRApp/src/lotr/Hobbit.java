package lotr;

// Multiple Inheritance → dari Character + 2 interface
public class Hobbit extends Character implements RingBearer, Fighter {
    public Hobbit(String name) {
        super(name, "Hobbit");
        setPowerLevel(50);
    }

    @Override
    public void carryRing() {
        System.out.println(getName() + " carries the One Ring...");
    }

    @Override
    public void fight() {
        System.out.println(getName() + " fights bravely with a small sword!");
    }
}
