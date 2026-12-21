package bookmanagement;

public class Book {

    private String bookId;
    private String bookName;
    private String author;
    private String category;
    private int quantity;
    private boolean active;

    public Book(String bookId, String bookName, String author,
                String category, int quantity) {

        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.category = category;
        this.quantity = quantity;
        this.active = true;
    }

    public String getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isActive() {
        return active;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}