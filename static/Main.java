class Mobile {
    String brand;
    int price;
    static String name = "aryan";

    public void show() {
        System.out.println(brand + " " + price + " " + name);
    }
}

public class Main {
    public static void main(String[] args) {
        Mobile m1 = new Mobile();
        Mobile m2 = new Mobile();
        m1.brand = "Apple";
        m1.price = 1200;
        // Mobile.name="Smartphone";
        m2.brand = "Samsung";
        m2.price = 1000;
        // Mobile.name="karthik";
        m1.show();
        m2.show();
    }
}
