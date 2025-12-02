package main;

import models.*;
import Utils.*;

public class Main {
    public static void main(String[] args) {

        AppUtils.sayHello();
        AppUtils.separator();

        Person.staticInfo();
        Item.staticInfo();
        Building.staticInfo();
        AppUtils.separator();

        Author a = ObjectFactory.createAuthor("Brandon Sanderson", 48);
        Book b = ObjectFactory.createBook("Mistborn", a, 541);
        Library l = ObjectFactory.createLibrary("City Library", "Main Street 10");

        AppUtils.separator();

        Utils.Storage.addPerson(a);
        Utils.Storage.addItem(b);
        Utils.Storage.addBuilding(l);

        AppUtils.separator();

        a.introduce();
        b.open();
        b.read();
        l.showAddress();

        Utils.AppUtils.separator();

        Utils.Storage.showAll();
    }
}