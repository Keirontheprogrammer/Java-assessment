package SectionB2.LibraryManagSys.Model.Model;


import java.util.ArrayList;

public class Member {


    private String memberId;
    private String pin;
    private ArrayList<Book> borrowedBooks;
    private int dailyBorrowCount;

    private static final int DAILY_LIMIT = 3;


    public Member(String memberId, String pin) {
        this.memberId = memberId;
        this.pin = pin;
        this.borrowedBooks = new ArrayList<>();
        this.dailyBorrowCount = 0;
    }


    public boolean validatePin(String inputPin) {
        return this.pin.equals(inputPin);
    }


    public boolean borrowBook(Book book) {

        if (!book.isAvailable()) {
            System.out.println("Book is not available.");
            return false;
        }

        if (dailyBorrowCount >= DAILY_LIMIT) {
            System.out.println("Daily borrowing limit reached.");
            return false;
        }

        borrowedBooks.add(book);
        book.markAsBorrowed();
        dailyBorrowCount++;

        return true;
    }


    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void resetDailyBorrowedCount() {
        dailyBorrowCount = 0;
    }


    public String getMemberId() {
        return memberId;
    }

    public int getDailyBorrowCount() {
        return dailyBorrowCount;
    }
}
