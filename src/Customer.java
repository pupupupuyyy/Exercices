public class Customer {
    protected String id;
    protected String name;

    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void printBaseInfo() {
        System.out.println("Клиент ID: " + id + ", Имя: " + name);
    }
}
