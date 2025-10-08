package mainapp;

import droids.*;
import battle.Battle;

import java.io.*;
import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Droid> droids = new ArrayList<>();
    private static final String BATTLE_LOG_FILE = "battle_log.txt";

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== БИТВА ДРОЇДІВ ===");
            System.out.println("1. Створити дроїда");
            System.out.println("2. Показати список дроїдів");
            System.out.println("3. Бій 1 на 1");
            System.out.println("4. Командний бій");
            System.out.println("5. Відтворити останній бій");
            System.out.println("6. Вийти");
            System.out.print("Вибір: ");

            int choice = readIntInRange(1, 6);
            switch (choice) {
                case 1 -> createDroid();
                case 2 -> showDroids();
                case 3 -> fightOneOnOne();
                case 4 -> teamBattle();
                case 5 -> replayBattle();
                case 6 -> System.exit(0);
            }
        }
    }

    private static void createDroid() {
        System.out.println("Оберіть тип елементального дроїда:");
        System.out.println("1. Вогняний");
        System.out.println("2. Водний");
        System.out.println("3. Вітряний");
        System.out.println("4. Земляний");
        int type = readIntInRange(1, 4);
        System.out.print("Введіть ім'я дроїда: ");
        String name = scanner.nextLine();

        Droid droid = switch (type) {
            case 1 -> new FireDroid(name);
            case 2 -> new WaterDroid(name);
            case 3 -> new WindDroid(name);
            case 4 -> new EarthDroid(name);
            default -> null;
        };

        droids.add(droid);
        System.out.println("Дроїда створено: " + droid);
    }

    private static void showDroids() {
        if (droids.isEmpty()) {
            System.out.println("Список порожній!");
            return;
        }
        System.out.println("\n=== Список дроїдів ===");
        for (int i = 0; i < droids.size(); i++)
            System.out.println((i + 1) + ". " + droids.get(i));
    }

    private static void fightOneOnOne() {
        if (droids.size() < 2) {
            System.out.println("Недостатньо дроїдів!");
            return;
        }
        showDroids();
        System.out.print("Оберіть першого дроїда: ");
        int i1 = readIntInRange(1, droids.size());
        System.out.print("Оберіть другого дроїда: ");
        int i2 = readIntInRange(1, droids.size());
        if (i1 == i2) {
            System.out.println("Не можна вибрати того самого дроїда!");
            return;
        }

        Droid d1 = cloneDroid(droids.get(i1 - 1));
        Droid d2 = cloneDroid(droids.get(i2 - 1));

        Battle battle = new Battle(List.of(d1), List.of(d2));
        String log = battle.startBattle();
        saveBattle(log);
    }

    private static void teamBattle() {
        if (droids.size() < 4) {
            System.out.println("Потрібно мінімум 4 дроїди!");
            return;
        }
        showDroids();
        System.out.println("Введіть 2 номери дроїдів для команди 1:");
        List<Droid> team1 = pickUniqueDroids(2);

        System.out.println("Введіть 2 номери дроїдів для команди 2:");
        List<Droid> team2 = pickUniqueDroids(2, team1);

        Battle battle = new Battle(team1, team2);
        String log = battle.startBattle();
        saveBattle(log);
    }

    private static void saveBattle(String log) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BATTLE_LOG_FILE))) {
            writer.write(log);
            System.out.println("Бій збережено у файл.");
        } catch (IOException e) {
            System.out.println("Помилка запису файлу: " + e.getMessage());
        }
    }

    private static void replayBattle() {
        try (BufferedReader reader = new BufferedReader(new FileReader(BATTLE_LOG_FILE))) {
            System.out.println("\n=== Відтворення бою ===");
            String line;
            while ((line = reader.readLine()) != null)
                System.out.println(line);
        } catch (IOException e) {
            System.out.println("Помилка читання файлу!");
        }
    }

    private static int readIntInRange(int min, int max) {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) {}
            System.out.print("Введіть число від " + min + " до " + max + ": ");
        }
    }

    private static List<Droid> pickUniqueDroids(int count) {
        return pickUniqueDroids(count, new ArrayList<>());
    }

    private static List<Droid> pickUniqueDroids(int count, List<Droid> exclude) {
        List<Droid> chosen = new ArrayList<>();
        while (chosen.size() < count) {
            System.out.print("→ Виберіть дроїда #" + (chosen.size() + 1) + ": ");
            int index = readIntInRange(1, droids.size());
            Droid candidate = droids.get(index - 1);
            if (exclude.contains(candidate) || chosen.contains(candidate)) {
                System.out.println("Цей дроїд уже вибраний!");
            } else {
                chosen.add(cloneDroid(candidate));
            }
        }
        return chosen;
    }

    private static Droid cloneDroid(Droid d) {
        if (d instanceof FireDroid) return new FireDroid(d.getName());
        if (d instanceof WaterDroid) return new WaterDroid(d.getName());
        if (d instanceof WindDroid) return new WindDroid(d.getName());
        if (d instanceof EarthDroid) return new EarthDroid(d.getName());
        return null;
    }
}