package models;

public class Author extends Person {
    public Author(String name, int age) {
        super(name, age);
    }

    @Override
    public void introduce() {
        System.out.println("Author.introduce — I'm writer " + name);
    }
}