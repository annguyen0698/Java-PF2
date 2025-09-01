/*
Class PrintedBook that extends Book and represents a printed book.
-	It should have:
-	A double field weight representing the weight of the printed book (in kilograms).
-	A constructor that accepts title, author, and weight.
-	Implement the getBookDetails() method to return details of the book in the format:
-	"Title: [title], Author: [author], Weight: [weight] kg"
-	Implement the getPrice() method to return the price of the printed book. Assume the price is calculated as:
-	Price = 10 + (weight * 2) (i.e., 10 dollars plus 2 dollars for every kilogram of weight).
 */
public class PrintedBooks extends Book
{
    protected double bookWeight; //representing the weight of the printed book (in kilograms)
    //A constructor that accepts title, author, and weight
    public PrintedBooks(String title, String author, double weight)
    {
        super(title, author);
        bookWeight = weight;
    }
    // getBookDetails() method to return details of the book in the format:
    // "Title: [title], Author: [author], Weight: [weight] kg"
    @Override
    public String getBookDetails()
    {
        String bookDetail;
        bookDetail = "Title: " + bookTitle + ", Author: " + bookAuthor +  ", Weight: " + bookWeight;
        return bookDetail;
    }
    //Implement the getPrice() method to return the price of the printed book. Assume the price is calculated as:
    //Price = 10 + (weight * 2) (i.e., 10 dollars plus 2 dollars for every kilogram of weight).
    @Override
    public double getPrice()
    {
        double bookPrice;
        bookPrice = 10 + (bookWeight * 2);
        return bookPrice;
    }
}
