import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("First Contact Dish", 12);

        // 5 валидных микробов (3 вида из First Contact + твоё имя)
        Microbe m1 = new Microbe("Dilyara", "Grazer", 70, 0.8);
        Microbe m2 = new Microbe("Scout", "Grazer", 65, 1.0);
        Microbe m3 = new Microbe("Apex", "Hunter", 55, 2.5);
        Microbe m4 = new Microbe("Spark", "Firefly", 60, 1.2);
        Microbe m5 = new Microbe("Titan", "Hunter", 30, 4.0);

        // 1 микроб с невалидными данными
        Microbe invalid = new Microbe("", "Grazer", 500, -3);
        System.out.println("Invalid input microbe: " + invalid);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);
        dish.add(invalid);

        // 9 тиков: кормим в начале (будет деление), затем перестаём (крупный Titan умрёт)
        for (int t = 1; t <= 9; t++) {
            if (t == 1 || t == 2) {
                dish.feedAll(20);
            }
            dish.tick();
            dish.printReport();
            dish.removeDead();
        }

        System.out.println("\n" + dish);
        Microbe best = dish.strongest();
        System.out.println("Strongest: " + (best != null ? best : "none"));
        System.out.printf(Locale.US, "Average energy: %.1f%n", dish.averageEnergy());
    }
}