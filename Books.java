class Book {
    int bookId;
    String title;
    String author;
    double price;
    void setDetails(int id, String t, String a, double p) {
        bookId = id;
        title = t;
        author = a;
        price = p;
    }
    void displayDetails() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs." + price);
        System.out.println("--------------------");
    }
}
public class Books {
    public static void main(String[] args){
      Book b1 = new Book();
      Book b2 = new Book();
      b1.setDetails(101, "Java Programming", "James Gosling", 500);
      b2.setDetails(102, "Python Basics", "Guido van Rossum", 450);
      b1.displayDetails();
      b2.displayDetails();
    }
}
