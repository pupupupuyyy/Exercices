public interface HomeInternetUser {
    default void connect() {
        System.out.println(">> Подключение через Оптоволокно (Домашняя сеть)");
    }
}
