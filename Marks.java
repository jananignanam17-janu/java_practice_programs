class MarksCalculator {
    int calculateTotal(int a, int b) {
        return a + b;
    }
    int calculateTotal(int a, int b, int c) {
        return a + b + c;
    }
    int calculateTotal(int a, int b, int c, int d) {
        return a + b + c + d;
    }
}
public class Marks {
    public static void main(String[] args) {
        MarksCalculator m = new MarksCalculator();
        System.out.println("Total of 2 subjects: " +
                m.calculateTotal(80, 90));
        System.out.println("Total of 3 subjects: " +
                m.calculateTotal(80, 90, 85));
        System.out.println("Total of 4 subjects: " +
                m.calculateTotal(80, 90, 85, 95));
    }
}
