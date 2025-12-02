package models;

public class Book extends Item {
    private Author author;
    private int pages;

    public Book(String title, Author author, int pages) {
        super(title);
        this.author = author;
        this.pages = pages;
    }

    @Override
    public void open() {
        System.out.println("Book.open — reading book " + title);
    }

    public void read() {
        System.out.println("Book.read — pages: " + pages);
    }

    @Override
    public String toString() {
        return "Book{title='" + title + "', pages=" + pages + "}";
    }
}
