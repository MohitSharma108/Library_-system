public class BookItem {
    private final int id;
    private final String name;
    private final String author;
    private final boolean issued;

    public BookItem(int id, String name, String author, boolean issued) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.issued = issued;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return issued;
    }

    @Override
    public String toString() {
        return name + "  |  " + author + "  |  " + (issued ? "Issued" : "Available");
    }
}
