package lotr;

// Hierarchical inheritance → subclass lain dari Character
public class Elf extends Character implements Fighter {
    public Elf(String name) {
        super(name, "Elf");
        setPowerLevel(80);
    }

    @Override
    public void fight() {
        System.out.println(getName() + " shoots arrows swiftly!");
    }
}
