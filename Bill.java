
class ElectricityBill {
    int consumerNo;
    String name;
    int units;
    double amount;
    void acceptDetails(int no, String n, int u) {
        consumerNo = no;
        name = n;
        units = u;
    }
    void calculateBill() {
        amount = units * 5;
    }
    void displayBill() {
        System.out.println("Consumer No: " + consumerNo);
        System.out.println("Name: " + name);
        System.out.println("Units: " + units);
        System.out.println("Bill Amount: Rs." + amount);
    }
}
public class Bill {
    public static void main(String[] args) {
        ElectricityBill e = new ElectricityBill();
        e.acceptDetails(101, "Rahul", 200);
        e.calculateBill();
        e.displayBill();
    }
}
