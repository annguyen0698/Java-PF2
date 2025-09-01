/*
•	A class Library that:
    -	Contains a list of Book objects.
    -	Provides the following methods:
    -	addBook(Book book) - Adds a book to the library.
    -	getTotalPrice() - Calculates and returns the total price of all books in the library.
    -	displayAllBooks() - Displays the details of all books in the library.
 */
import java.util.ArrayList;

public class Library
{   protected ArrayList<Book> listOfBook;
    public Library()
    {
        listOfBook = new ArrayList<>();
    }
    //addBook(Book book) - Adds a book to the library.
    public void addBook(Book book)
    {
        listOfBook.add(book);
    }
    //getTotalPrice() - Calculates and returns the total price of all books in the library.
    public double getTotalPrice()
    {
        double totalBookPrice = 0;
        for (Book book : listOfBook)
        {
            totalBookPrice += book.getPrice();
        }
        return totalBookPrice;
    }
    //displayAllBooks() - Displays the details of all books in the library.
    public void displayAllBooks()
    {
        for(Book book : listOfBook)
        {
            System.out.println(book.getBookDetails());
        }
    }

}
