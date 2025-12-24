public class Tariff {
    private String name;
    private int speedMbps;
    private double price;

    public Tariff(String name, int speedMbps, double price) {
        this.name = name;
        this.speedMbps = speedMbps;
        this.price = price;
    }

    // --- УПРАЖНЕНИЕ 3: Copy Constructor (объект как аргумент) ---
    public Tariff(Tariff other) {
        this.name = other.name + " (Copy)";
        this.speedMbps = other.speedMbps;
        this.price = other.price;
    }

    // --- УПРАЖНЕНИЕ 2: Аналог оператора "+" ---
    // Принимает объект, возвращает новый объект
    public Tariff combine(Tariff other) {
        String newName = "Combo: " + this.name + " + " + other.name;
        int maxSpeed = Math.max(this.speedMbps, other.speedMbps);
        double totalPrice = this.price + other.price;
        return new Tariff(newName, maxSpeed, totalPrice);
    }

    // --- УПРАЖНЕНИЕ 2: Аналог оператора ">" ---
    public boolean isFasterThan(Tariff other) {
        return this.speedMbps > other.speedMbps;
    }

    // --- УПРАЖНЕНИЕ 3: Метод возвращает объект ---
    // Сравнивает эффективность (цена/скорость)
    public static Tariff getBestValue(Tariff t1, Tariff t2) {
        if (t2 == null) return t1;
        if (t1 == null) return t2;

        double ratio1 = (t1.speedMbps > 0) ? t1.price / t1.speedMbps : Double.MAX_VALUE;
        double ratio2 = (t2.speedMbps > 0) ? t2.price / t2.speedMbps : Double.MAX_VALUE;

        return (ratio1 < ratio2) ? t1 : t2;
    }

    @Override
    public String toString() {
        return String.format("Тариф '%s': %d Mbps за %.2f руб.", name, speedMbps, price);
    }
}
