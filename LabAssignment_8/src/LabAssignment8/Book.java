/*
An abstract class Book that represents a generic book in the library. This class should have:
-	A String field title representing the title of the book.
-	A String field author representing the author of the book.
-	A constructor that accepts title and author.
-	An abstract method getBookDetails(), which returns a String containing detailed information about the book (e.g., "Title: The Great Gatsby, Author: F. Scott Fitzgerald").
-	An abstract method getPrice(), which returns the price of the book as a double.

 */
public abstract class Book
{
    protected String bookTitle;       //Representing the title of the book.
    protected String bookAuthor;      //Representing the author of the book.
    //	A constructor that accepts title and author.
    public Book(String title, String author)
    {
       bookTitle = title;
       bookAuthor = author;
    }
    //An abstract method getBookDetails()
    //This method returns a String containing detailed information about the book (e.g., "Title: The Great Gatsby, Author: F. Scott Fitzgerald").
    public abstract String getBookDetails();

    //An abstract method getPrice()
    //This method returns the price of the book as a double.
    public abstract double getPrice();
}
