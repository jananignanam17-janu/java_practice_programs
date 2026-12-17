
class Mobile {
    String brand;
    String model;
    double price;

    // Constructor
    Mobile(String b, String m, double p) {
        brand = b;
        model = m;
        price = p;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: Rs." + price);
    }
}

public class Phones {
    public static void main(String[] args) {
        Mobile m1 = new Mobile("Samsung", "Galaxy S24", 75000);
        Mobile m2 = new Mobile("Apple", "iPhone 16", 80000);
        m1.display();
        System.out.println("------------------");
        m2.display();
    }
}
