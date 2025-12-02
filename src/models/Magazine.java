package models;

public class Magazine extends Item {
    private int issue;

    public Magazine(String title, int issue) {
        super(title);
        this.issue = issue;
    }

    @Override
    public void open() {
        System.out.println("Magazine.open — issue #" + issue);
    }
}
