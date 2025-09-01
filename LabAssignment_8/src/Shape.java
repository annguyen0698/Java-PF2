/*
Abstract Shape Class:
•	Create an abstract class Shape that represents a generic geometric shape. This class should have:
    o	An abstract method area(), which returns the area of the shape (a double value).
    o	An abstract method perimeter(), which returns the perimeter of the shape (a double value).
*/
public abstract class Shape
{
    public abstract double area();
    public abstract double perimeter();
    public abstract String toString();
}
