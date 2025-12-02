package models;

public class Building {
    protected String address;

    public Building(String address) {
        this.address = address;
    }

    public static void staticInfo() {
        System.out.println("Building.staticInfo — Base class of buildings");
    }

    public void showAddress() {
        System.out.println("Building.showAddress — " + address);
    }

    @Override
    public String toString() {
        return "Building{address='" + address + "'}";
    }
}
