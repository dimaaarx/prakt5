package models;

public class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public static void staticInfo() {
        System.out.println("Person.staticInfo — This is base class of humans");
    }

    public void introduce() {
        System.out.println("Person.introduce — " + name);
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}