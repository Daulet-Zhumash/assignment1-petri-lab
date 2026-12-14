public class Main {

    public static void main(String[] args) {

        PetriDish dish = new PetriDish("My Petri Dish", 15);

        Microbe m1 = new Microbe("Daulet", "E.coli", 90, 1.0);
        Microbe m2 = new Microbe("Ibra", "E.coli", 85, 1.5);
        Microbe m3 = new Microbe("Zhori", "Salmonella", 95, 2.0);
        Microbe m4 = new Microbe("Simba", "Salmonella", 10, 3.0);
        Microbe m5 = new Microbe("Fah", "E.coli", 60, 0.5);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        Microbe invalid = new Microbe("", "E.coli", 500, -3);

        System.out.println("Invalid input test:");
        System.out.println(invalid);

        for (int i = 0; i < 8; i++) {

            System.out.println("\n===== TICK " + (i + 1) + " =====");

            int daughters = dish.tick();

            System.out.println("New daughters: " + daughters);

            dish.printReport();

            int removed = dish.removeDead();

            if (removed > 0) {
                System.out.println("Removed dead microbes: " + removed);
            }
        }

        System.out.println("\n===== FINAL RESULTS =====");

        System.out.println(dish);

        Microbe strongest = dish.strongest();

        if (strongest != null) {
            System.out.println("Strongest: " + strongest);
        } else {
            System.out.println("No living microbes.");
        }

        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}

