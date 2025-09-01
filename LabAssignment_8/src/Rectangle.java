/*
•	Create a class Rectangle that inherits from Shape and represents a rectangle.
•	It should have:
    -	A constructor that takes the width and height of the rectangle.
    -	Implement the area() and perimeter() methods based on the formula:
    -	Area = width * height
    -	Perimeter = 2 * (width + height)
    -	Override the toString() method to describe the rectangle, e.g., "Rectangle with width 4.0 and height 6.0".
 */
public class Rectangle extends Shape
{
    protected double rectangleWidth;
    protected double rectangleHeight;
    //A constructor that takes the width and height of the rectangle.
    public Rectangle (double width, double height)
    {
        rectangleWidth = width;
        rectangleHeight = height;
    }
    //Implement the area() method based on formula: Area = width * height
    @Override
    public double area()
    {
        double rectangleArea;
        rectangleArea = rectangleHeight * rectangleWidth;
        return rectangleArea;
    }

    //Implement the perimeter() method based on formula: Perimeter =  2 * (width + height)
    @Override
    public double perimeter()
    {
        double rectanglePerimeter;
        rectanglePerimeter = 2 * (rectangleWidth + rectangleHeight);
        return rectanglePerimeter;
    }
    //The toString() method to describe the rectangle,
    @Override
    public String toString()
    {
        String rectangleToString;
        rectangleToString = "RECTANGLE\nRectangle with width " + rectangleWidth + " and height " + rectangleHeight;
        return rectangleToString;
    }
}
