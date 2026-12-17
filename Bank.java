
class BankAccount {
    String name;
    int accountNo;
    double balance;
    BankAccount(String n) {
        name = n;
    }
    BankAccount(String n, int a) {
        name = n;
        accountNo = a;
    }
    BankAccount(String n, int a, double b) {
        name = n;
        accountNo = a;
        balance = b;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Account No: " + accountNo);
        System.out.println("Balance: Rs." + balance);
        System.out.println("------------------");
    }
}
public class Bank {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount("jan");
        BankAccount b2 = new BankAccount("juno", 101);
        BankAccount b3 = new BankAccount("diya", 102, 5000);
        b1.display();
        b2.display();
        b3.display();
    }
}
