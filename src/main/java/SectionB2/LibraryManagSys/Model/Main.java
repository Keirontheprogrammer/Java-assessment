package SectionB2.LibraryManagSys.Model;


import SectionB2.LibraryManagSys.Model.Model.Book;
import SectionB2.LibraryManagSys.Model.Model.Member;
import SectionB2.LibraryManagSys.Model.service.Library;


public class Main {

    public static void main(String[] args) {

        Library library = new Library("City Library");


        library.addBook(new Book("B1", "Java Basics", "James Gosling"));
        library.addBook(new Book("B2", "Data Structures", "Mark Allen"));
        library.addBook(new Book("B3", "Operating Systems", "Tanenbaum"));


        library.registerMember(new Member("M1", "1234"));
        library.registerMember(new Member("M2", "5678"));



    }
}