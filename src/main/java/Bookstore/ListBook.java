package Bookstore;

public class ListBook {
    public static void ListBook() {
        if (BookstoreApp.getBooks().isEmpty()) {
            System.out.println("There are no books in the list");
        } else {
            for (Book book : BookstoreApp.getBooks()) {
                System.out.println("Title: " + book.getTitle());
                System.out.println("Author: " + book.getAuthor());
                System.out.println("ISBN: " + book.getISBN());
                System.out.println("Page count: " + book.getPageCount());
            }
        }
        BookstoreApp.BookstoreApp();
    }
}
