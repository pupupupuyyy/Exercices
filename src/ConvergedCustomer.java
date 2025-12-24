public class ConvergedCustomer extends Customer implements MobileInternetUser, HomeInternetUser {
    private Tariff currentTariff;

    public ConvergedCustomer(String id, String name) {
        super(id, name);
    }

    public void setTariff(Tariff t) {
        this.currentTariff = t;
    }

    public Tariff getTariff() {
        return this.currentTariff;
    }

    // --- УПРАЖНЕНИЕ 1: Решение проблемы ромба ---
    // Переопределяем метод connect(), чтобы разрешить конфликт default-методов
    @Override
    public void connect() {
        System.out.println("Клиент " + name + " инициирует подключение...");
        // Явно вызываем методы обоих интерфейсов
        MobileInternetUser.super.connect();
        HomeInternetUser.super.connect();
    }
}
