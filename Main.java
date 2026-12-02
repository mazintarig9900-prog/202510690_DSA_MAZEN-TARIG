public class Main {

    public static void main(String[] args) {

        Coffee coffee = new Coffee("Java Cafe", "Kigali", "Cappuccino", 2500);

        System.out.println(coffee.getName());
        System.out.println(coffee.getLocation());
        System.out.println(coffee.getType());
        System.out.println(coffee.getPrice());
    }
}