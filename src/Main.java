import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {

    // Паттерны для проверки ввода
    private static final Pattern DIGIT_PATTERN = Pattern.compile("\\d+");
    private static final Pattern DOUBLE_PATTERN = Pattern.compile("\\d+(\\.\\d+)?");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- ТЕСТ УПРАЖНЕНИЯ 1 ---
        System.out.println("=== Упражнение 1: Проблема ромба ===");
        ConvergedCustomer client = new ConvergedCustomer("101", "Иван Иванов");
        client.printBaseInfo();
        client.connect(); // Вызовет обе реализации connect()

        // --- ТЕСТ УПРАЖНЕНИЙ 2 и 3 ---
        System.out.println("\n=== Упражнение 2 и 3: Операторы и Объекты ===");

        System.out.println("--- Ввод Тарифа 1 ---");
        Tariff t1 = readTariffFromConsole(scanner);

        System.out.println("\n--- Ввод Тарифа 2 ---");
        Tariff t2 = readTariffFromConsole(scanner);

        System.out.println("\n--- Результаты ---");
        System.out.println("Тариф 1: " + t1);
        System.out.println("Тариф 2: " + t2);

        // Упр 2: Сравнение
        if (t1.isFasterThan(t2)) {
            System.out.println("-> Тариф 1 быстрее.");
        } else {
            System.out.println("-> Тариф 2 быстрее или такой же.");
        }

        // Упр 2: Сложение ("оператор +")
        Tariff combined = t1.combine(t2);
        System.out.println("-> Объединенный тариф (Combine): " + combined);

        // Упр 3: Функция с объектами-аргументами
        Tariff bestValue = Tariff.getBestValue(t1, t2);
        System.out.println("-> Самый выгодный тариф (Best Value): " + bestValue);

        // Связываем клиента с тарифом
        client.setTariff(bestValue);
        System.out.println("Клиенту назначен тариф: " + client.getTariff());

        scanner.close();
    }

    // Вспомогательный метод для ввода тарифа
    private static Tariff readTariffFromConsole(Scanner scanner) {
        System.out.print("Название: ");
        String name = scanner.nextLine();

        int speed = getIntInput(scanner, "Скорость (Mbps): ");
        double price = getDoubleInput(scanner, "Цена: ");

        return new Tariff(name, speed, price);
    }

    private static int getIntInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (DIGIT_PATTERN.matcher(input).matches()) {
                return Integer.parseInt(input);
            }
            System.out.println("Ошибка! Введите целое число.");
        }
    }

    private static double getDoubleInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (DOUBLE_PATTERN.matcher(input).matches()) {
                return Double.parseDouble(input);
            }
            System.out.println("Ошибка! Введите число (можно с точкой).");
        }
    }
}
