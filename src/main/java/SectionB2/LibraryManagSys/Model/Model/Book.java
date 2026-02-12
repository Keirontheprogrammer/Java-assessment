package SectionB2.LibraryManagSys.Model.Model;


public class Book {


    private String bookID;
    private String title;
    private String author;
    private boolean isAvailable;


    public Book(String bookID, String title, String author) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.isAvailable = true; // default when created
    }


    public void markAsBorrowed() {
        isAvailable = false;
    }


    public void markAsReturned() {
        isAvailable = true;
    }


    public boolean isAvailable() {
        return isAvailable;
    }


    public String getBookID() {
        return bookID;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }
}
