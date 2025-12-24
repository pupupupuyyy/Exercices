public interface MobileInternetUser {
    default void connect() {
        System.out.println(">> Подключение через LTE/5G (Мобильная сеть)");
    }
}
