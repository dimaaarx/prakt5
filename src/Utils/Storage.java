package Utils;

import models.*;
import java.util.ArrayList;

public class Storage {
    public static ArrayList<Person> persons = new ArrayList<>();
    public static ArrayList<Item> items = new ArrayList<>();
    public static ArrayList<Building> buildings = new ArrayList<>();

    public static void addPerson(Person p) {
        System.out.println("Storage.addPerson");
        persons.add(p);
    }

    public static void addItem(Item i) {
        System.out.println("Storage.addItem");
        items.add(i);
    }

    public static void addBuilding(Building b) {
        System.out.println("Storage.addBuilding");
        buildings.add(b);
    }

    public static void showAll() {
        System.out.println("Storage.showAll — objects saved:");
        System.out.println(persons);
        System.out.println(items);
        System.out.println(buildings);
    }
}
