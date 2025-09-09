package Bookstore;
import java.util.Scanner;

public class AddBook {
    public static void AddBook() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter title: ");
        String title = scanner.nextLine();
        System.out.print("Enter author: ");
        String author = scanner.nextLine();
        System.out.print("Enter ISBN: ");
        int isbn = scanner.nextInt();
        System.out.print("Enter page count: ");
        int pageCount = scanner.nextInt();
        Book book = new Book(title, author, isbn, pageCount);
        BookstoreApp.addBook(book);
        System.out.println(book.getTitle() + " has been added to the list");
        BookstoreApp.BookstoreApp();
    }
}
