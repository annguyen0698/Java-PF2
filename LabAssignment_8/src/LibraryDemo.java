/*
This program will create a LibraryDemo Class:
•	Contains at least 5 books.
•	Output the total price of all books
•	Display the details of all books in the library.
Written by: An Nguyen
Date: 05/08/2025
*/
public class LibraryDemo
{
    public static void main(String[] args)
    {
        Library myLibrary = new Library();

        //Create 5 book objects
        Ebook book1 = new Ebook("Zero To One", "Peter Thiel", "3.0");
        Ebook book2 = new Ebook("Same As Ever", "Morgan Housel", "4.5");
        PrintedBooks book3 = new PrintedBooks("Start With Why", "Simon Sinek", 1.0);
        PrintedBooks book4 = new PrintedBooks("Atomic Habits", "James Clear", 1.1);
        PrintedBooks book5 = new PrintedBooks("The One Thing", "Gary Keller and Jay Papasan", 1.2);

        // Add 5 books to the library list
        myLibrary.addBook(book1);
        myLibrary.addBook(book2);
        myLibrary.addBook(book3);
        myLibrary.addBook(book4);
        myLibrary.addBook(book5);

        //Output the total price of all books
        System.out.print("TOTAL PRICE OF ALL BOOKS: ");
        System.out.println(myLibrary.getTotalPrice());
        System.out.println();

        //Display the details of all books in the library.
        System.out.println("DETAILS OF ALL BOOKS IN THE LIBRARY");
        myLibrary.displayAllBooks();
    }
}
