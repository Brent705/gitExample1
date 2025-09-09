package Bookstore;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BookstoreApp {
    private static final List<Book> books = new ArrayList<Book>();
    public static void addBook(Book book) {
        books.add(book);
    }
    public static List<Book> getBooks() {
        return books;
    }
    public static void sampleBooks() {
        books.add(new Book("To Kill a Mockingbird", "Harper Lee", 1998, 336));
        books.add(new Book("Berserk Volume 1", "Kenatro Miura", 1989, 224));
        books.add(new Book("The Great Gatsby", "F. Scott Fitzgerald", 1925, 208));
        books.add(new Book("The Hobbit", "J.R.R. Tolkien", 1937, 320));
    }
    public static void BookstoreApp() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bookstore Application");
        System.out.println("-------------------");
        System.out.println("1. Add Book");
        System.out.println("2. Delete Book");
        System.out.println("3. Edit Book");
        System.out.println("4. List Books");
        System.out.println("99. Exit");
        System.out.println("-------------------");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                AddBook.AddBook();
                break;
            case 2:
                DeleteBook.DeleteBook();
                break;
            case 3:
                EditBook.EditBook();
                break;
            case 4:
                ListBook.ListBook();
                break;
            case 99:
                System.out.println("Goodbye!");
                break;
            default:
                System.out.println("Invalid choice, try again");
                ListBook.ListBook();
                break;
        }
    }
}
