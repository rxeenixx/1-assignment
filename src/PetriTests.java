public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        // --- Normal cases ---
        Microbe g = new Microbe("Grazer1", "Grazer", 60, 1.5);
        check("normal metabolism for 1.5 is 5", g.metabolism() == 5);
        check("normal eat adds food", g.eat(15) && g.getEnergy() == 75);

        PetriDish dish = new PetriDish("LabDish", 5);
        check("normal add adds microbe", dish.add(g) && dish.getCount() == 1);
        dish.feedAll(10);
        check("normal feedAll feeds microbes", g.getEnergy() == 85);

        // --- Boundary cases ---
        Microbe edge = new Microbe("Firefly1", "Firefly", 81, 0.5);
        check("boundary energy 81 canDivide", edge.canDivide());
        Microbe daughter = edge.divide();
        check("boundary divide odd energy 81 -> 40/40 and gen 2",
                daughter != null && edge.getEnergy() == 40
                        && daughter.getEnergy() == 40 && daughter.getGeneration() == 2);

        edge.eat(Integer.MAX_VALUE);
        check("boundary eat huge food caps at 100 without overflow", edge.getEnergy() == 100);

        Microbe zeroEnergy = new Microbe("Zero", "Hunter", 0, 10.0);
        check("boundary energy 0 starts alive", zeroEnergy.isAlive());
        zeroEnergy.live();
        check("boundary energy 0 dies on first live()", !zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0);

        // --- Invalid cases ---
        Microbe bad = new Microbe("   ", null, -10, Double.NaN);
        check("invalid constructor defaults applied",
                bad.getName().equals("microbe")
                        && bad.getSpecies().equals("unknown")
                        && bad.getEnergy() == 50
                        && bad.getSize() == 1.0);
        check("invalid setName/setSize rejected",
                !bad.setName("") && !bad.setSize(Double.NaN) && !bad.setSize(10.5));
        check("invalid eat negative/dead rejected",
                !bad.eat(-5) && !zeroEnergy.eat(10));

        PetriDish badDish = new PetriDish("  ", 0);
        check("invalid dish label/capacity defaults to dish and 10",
                badDish.getLabel().equals("dish") && badDish.getCapacity() == 10);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}