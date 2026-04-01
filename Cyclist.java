class Cyclist {
    String name;
    double endurance;
    double springAbility;
    double preparation;

    public Cyclist(String name, double endurance, double springAbility, double preparation) {
        this.name = name;
        setEndurance(endurance); // this line is calling the setter method, it simply assigns the value to the
                                 // instance variable
        setSpringAbility(springAbility);
        setPreparation(preparation); // when you set, you need to do set(UpperCase)
    }

    public void setEndurance(double endurance) {
        if (endurance < 1 || endurance > 100) { // this line ensures that the endurance is between 1 and 100 using '||'
            System.out.println("Endurance must be between 1 and 100");
        } else {
            this.endurance = endurance;
        }
    }

    public void setSpringAbility(double springAbility) {
        if (springAbility < 1 || springAbility > 100) {
            System.out.println("Spring Ability must be between 1 and 100");
        } else {
            this.springAbility = springAbility;
        }
    }

    public void setPreparation(double preparation) {
        if (preparation < 1 || preparation > 100) {
            System.out.println("Preparation must be between 1 and 100");
        } else {
            this.preparation = preparation;
        }
    }

    public double race() {
        return (0.5 * preparation + 0.25 * endurance + 0.25 * springAbility);
    }

    public class Main {
        public static void main(String[] args) {
            Cyclist cyclist1 = new Cyclist("Syed", 80, 60, 40);
            double performance1 = cyclist1.race();
            System.out.println("The performance of " + cyclist1.name + " is " + performance1);
        }
    }
}