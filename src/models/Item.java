package models;

public class Item {
    protected String title;

    public Item(String title) {
        this.title = title;
    }

    public static void staticInfo() {
        System.out.println("Item.staticInfo — Base class of readable items");
    }

    public void open() {
        System.out.println("Item.open — opening " + title);
    }

    @Override
    public String toString() {
        return "Item{title='" + title + "'}";
    }
}
