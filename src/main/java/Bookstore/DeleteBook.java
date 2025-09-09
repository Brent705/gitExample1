package Bookstore;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class DeleteBook {
    public static void DeleteBook() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Which book do you want to delete?: ");
        String bookTitle = scanner.nextLine();
        List<Book> books = BookstoreApp.getBooks();
        boolean found = false;
        Iterator<Book> iterator = books.iterator();
        while (iterator.hasNext()) {
            Book book = iterator.next();
            if (book.getTitle().equals(bookTitle)) {
                iterator.remove();
                found = true;
                System.out.println(book.getTitle() + " was deleted");
                break;
            }
        }
        if (!found) {
            System.out.println("That book is not in the book list");
        }
        BookstoreApp.BookstoreApp();
    }
}
