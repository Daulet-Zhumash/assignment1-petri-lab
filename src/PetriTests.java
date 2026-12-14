public class PetriTests {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {

        Microbe m = new Microbe("Bob", "E.coli", 50, 1.0);

        check("initial energy", m.getEnergy() == 50);

        check("initial generation", m.getGeneration() == 1);

        check("initial alive", m.isAlive());

        check("eat food", m.eat(20) && m.getEnergy() == 70);

        Microbe minEnergy = new Microbe("Min", "E.coli", 0, 0.5);
        Microbe maxEnergy = new Microbe("Max", "E.coli", 100, 10.0);

        check("minimum energy", minEnergy.getEnergy() == 0);

        check("maximum energy", maxEnergy.getEnergy() == 100);

        check("minimum size", minEnergy.getSize() == 0.5);

        Microbe invalid = new Microbe("", "", 500, -3);

        check("invalid name", invalid.getName().equals("microbe"));

        check("invalid species", invalid.getSpecies().equals("unknown"));

        check("invalid energy", invalid.getEnergy() == 50);

        PetriDish dish = new PetriDish("Test Dish", 5);
        Microbe testMicrobe = new Microbe("Test", "E.coli");

        check("initial dish count", dish.getCount() == 0);

        check("add microbe", dish.add(testMicrobe));

        check("updated dish count", dish.getCount() == 1);

        System.out.println("\n===== TEST RESULTS =====");

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}