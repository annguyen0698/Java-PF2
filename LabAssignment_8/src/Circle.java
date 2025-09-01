/*
Circle Class:
•	Create a class Circle that inherits from Shape and represents a circle.
•	It should have:
    -	A constructor that takes the radius of the circle.
    -	Implement the area() and perimeter() methods based on the formula:
    -	Area = π * radius²
    -	Perimeter = 2 * π * radius
    -	Override the toString() method to describe the circle, e.g., "Circle with radius 5.0".

 */
public class Circle extends Shape
{
    protected double circleRadius;

    //A constructor that takes the radius of the circle
    public Circle (double radius)
    {
        circleRadius = radius;
    }
    //Implement the area() method based on formula: Area = π * radius²
    @Override
    public double area()
    {
        double circleArea;
        circleArea = Math.PI * circleRadius * circleRadius;
        return circleArea;
    }

    //Implement the perimeter() method based on formula: Perimeter = 2 * π * radius
    @Override
    public double perimeter()
    {
        double circlePerimeter;
        circlePerimeter = 2 * Math.PI * circleRadius;
        return circlePerimeter;
    }
    // the toString() method to describe the circle
    @Override
    public String toString()
    {
        String circleToString;
        circleToString = "CIRCLE\nCircle with radius: " + circleRadius;
        return circleToString;
    }

}
