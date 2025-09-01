/*
Class Ebook that extends Book and represents an ebook.
•	It should have:
    -	A String field fileSize representing the file size of the ebook (in MB).
    -	A constructor that accepts title, author, and fileSize.
    -	Implement the getBookDetails() method to return details of the ebook in the format:
    -	"Title: [title], Author: [author], File Size: [fileSize] MB"
    -	Implement the getPrice() method to return the price of the ebook. Assume the price is calculated as:
    -	Price = 5 + (fileSize * 0.5) (i.e., 5 dollars plus 0.5 dollars for every MB of file size).
 */
public class Ebook extends Book
{
    protected String bookFileSize;  // variable that representing the file size of the ebook

    //A constructor that accepts title, author, and fileSize
    public Ebook(String title, String author, String fileSize)
    {
        super(title, author);
        bookFileSize = fileSize;
    }
    //the getBookDetails() method to return details of the ebook in the format:
    // "Title: [title], Author: [author], File Size: [fileSize] MB"
    @Override
    public String getBookDetails()
    {
        String bookDetail;
        bookDetail = "Title: " + bookTitle + ", Author: " + bookAuthor + ", File Size: " + bookFileSize + " MB";
        return bookDetail;
    }
    //Implement the getPrice() method to return the price of the ebook. Assume the price is calculated as:
    //Price = 5 + (fileSize * 0.5) (i.e., 5 dollars plus 0.5 dollars for every MB of file size).
    @Override
    public double getPrice()
    {
        double bookPrice;
        double fileSizeNum = Double.parseDouble(bookFileSize);
        bookPrice = 5 + (fileSizeNum * 0.5);
        return bookPrice;
    }
}
