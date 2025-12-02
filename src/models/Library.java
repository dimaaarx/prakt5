package models;

public class Library extends Building {
    private String name;

    public Library(String name, String address) {
        super(address);
        this.name = name;
    }

    @Override
    public void showAddress() {
        System.out.println("Library.showAddress — " + name + " at " + address);
    }

    @Override
    public String toString() {
        return "Library{name='" + name + "', address='" + address + "'}";
    }
}
