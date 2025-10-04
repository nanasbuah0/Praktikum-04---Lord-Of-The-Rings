package lotr;

public class Character {
    private String name;
    private String race;
    private int powerLevel;

    public Character(String name, String race) {
        this.name = name;
        this.race = race;
        this.powerLevel = 0;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRace() { return race; }
    public void setRace(String race) { this.race = race; }

    public int getPowerLevel() { return powerLevel; }
    public void setPowerLevel(int powerLevel) { this.powerLevel = powerLevel; }

    // ANSI Colors
    public String getColor() {
        switch(race) {
            case "Hobbit": return "\u001B[32m"; // hijau
            case "Elf": return "\u001B[34m";    // biru
            case "Dwarf": return "\u001B[31m";  // merah
            default: return "\u001B[0m";        // default putih
        }
    }

    public void showInfo() {
        String color = getColor();
        String reset = "\u001B[0m";
        System.out.println(color + "[" + race + "] " + name + " | Power: " + powerLevel + reset);
    }
}
