package Utils;

import models.*;

public class ObjectFactory {
    public static Author createAuthor(String name, int age) {
        System.out.println("ObjectFactory.createAuthor");
        return new Author(name, age);
    }

    public static Book createBook(String title, Author author, int pages) {
        System.out.println("ObjectFactory.createBook");
        return new Book(title, author, pages);
    }

    public static Library createLibrary(String name, String address) {
        System.out.println("ObjectFactory.createLibrary");
        return new Library(name, address);
    }
}
