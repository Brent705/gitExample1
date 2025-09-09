package Bookstore;

public class Book {
    private String title;
    private String author;
    private int ISBN;
    private int pageCount;

    public Book(String title, String author, int ISBN, int pageCount) {
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
        this.pageCount = pageCount;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getISBN() {
        return ISBN;
    }

    public int getPageCount() {
        return pageCount;
    }
}
