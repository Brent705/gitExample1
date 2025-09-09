package Bookstore;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class EditBook {
    public static void EditBook() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Which book do you want to edit?: ");
        String bookTitle = scanner.nextLine();
        List<Book> books = BookstoreApp.getBooks();
        boolean found = false;
        Iterator<Book> iterator = books.iterator();
        while (iterator.hasNext()) {
            Book book = iterator.next();
            if (book.getTitle().equals(bookTitle)) {
                iterator.remove();
                found = true;
                AddBook.AddBook();
                break;
            }
        }
        if (!found) {
            System.out.println("That book is not in the book list");
        }
    }
}
