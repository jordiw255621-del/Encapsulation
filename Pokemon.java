class Pokemon {
    private String name;
    private int level;
    private String pokemonType;
    private int health;

    public Pokemon(String name, int level, String pokemonType) {
        this.name = name;
        this.level = level;
        this.pokemonType = pokemonType;
        this.health = level * 10;
    }

    public void takeDamage(int damage) {
        health -= damage;
        System.out.println(name + " took " + damage + " damage.");
        System.out.println("Health is now: " + health);
    }

    public void attack(Pokemon target) {
        int damage = level * 2;
        System.out.println(name + " attacks " + target.getName());
        target.takeDamage(damage);
    }

    public String toString() {
        return "Name: " + name + ", Type: " + pokemonType + ", Level: " + level + ", Health: " + health;
    }

    // getter methods
    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public String getPokemonType() {
        return pokemonType;
    }

    public int getHealth() {
        return health;
    }

    public class Main {
        public static void main(String[] args) {
            Pokemon p1 = new Pokemon("Pikachu", 10, "Electric");
            Pokemon p2 = new Pokemon("Charmander", 8, "Fire");

            System.out.println(p1);
            System.out.println(p2);

            p1.attack(p2);
            p2.takeDamage(10);
        }
    }
}