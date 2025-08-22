package beans;

public class Book {
    private int bookId;
    private String bookName;
    private String author;
    private int copies;

    public Book(int bookId, String bookName, String author, int copies) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.copies = copies;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public int getCopies() {
        return copies;
    }

    public void setCopies(int copies) {
        this.copies = copies;
    }
}
