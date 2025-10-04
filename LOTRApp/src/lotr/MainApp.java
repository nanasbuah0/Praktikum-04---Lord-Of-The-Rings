package lotr;

public class MainApp {
    public static void main(String[] args) {
        String bold = "\u001B[1m";
        String reset = "\u001B[0m";

        System.out.println(bold + "==================================" + reset);
        System.out.println(bold + "   ⚔️ THE LORD OF THE RINGS ⚔️   " + reset);
        System.out.println(bold + "==================================" + reset);

        Hobbit frodo = new Hobbit("Frodo");
        Elf legolas = new Elf("Legolas");
        Dwarf gimli = new Dwarf("Gimli");

        System.out.println("\n--- Character Info ---");
        frodo.showInfo();
        legolas.showInfo();
        gimli.showInfo();

        System.out.println("\n--- Actions ---");
        System.out.println(frodo.getColor() + "Frodo carries the One Ring..." + reset);
        System.out.println(frodo.getColor() + "Frodo fights bravely with a small sword!" + reset);
        System.out.println(legolas.getColor() + "Legolas shoots arrows swiftly!" + reset);
        System.out.println(gimli.getColor() + "Gimli swings his mighty axe!" + reset);

        System.out.println("\n" + bold + "==================================" + reset);
        System.out.println(bold + "    🌟 The Fellowship Begins 🌟   " + reset);
        System.out.println(bold + "==================================" + reset);
    }
}
