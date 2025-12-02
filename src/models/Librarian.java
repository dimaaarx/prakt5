package models;

public class Librarian extends Person {
    public Librarian(String name, int age) {
        super(name, age);
    }

    @Override
    public void introduce() {
        System.out.println("Librarian.introduce — I'm librarian " + name);
    }
}