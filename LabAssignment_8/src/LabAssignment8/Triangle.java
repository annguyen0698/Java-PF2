/*
•	Create a class Triangle that inherits from Shape and represents a triangle.
•	It should have:
    -	A constructor that takes the lengths of the three sides of the triangle.
    -	Implement the area() and perimeter() methods. For the area of a triangle, use Heron's formula:
    -	Perimeter = side1 + side2 + side3
    -	Semi-perimeter (s) = (side1 + side2 + side3) / 2
    -	Area = √(s * (s - side1) * (s - side2) * (s - side3))
    -	Override the toString() method to describe the triangle, e.g., "Triangle with sides 3.0, 4.0, and 5.0".

 */
public class Triangle extends Shape
{
    protected double triangleSide1;
    protected double triangleSide2;
    protected double triangleSide3;

    //	A constructor that takes the lengths of the three sides of the triangle.
    public Triangle (double side1, double side2, double side3)
    {
        triangleSide1 = side1;
        triangleSide2 = side2;
        triangleSide3 = side3;
    }
    //Implement the area() method based on formula: Area = width * height

    //Implement the perimeter() method based on formula: Perimeter = side1 + side2 + side3
    @Override
    public double perimeter()
    {
        double trianglePerimeter;
        trianglePerimeter = triangleSide1 + triangleSide2 + triangleSide3;
        return trianglePerimeter;
    }
    //Implement the semi-perimeter() method based on formula: emi-perimeter (s) = (side1 + side2 + side3) / 2
    public double semiPerimeter()
    {
        double triangleSemiPerimeter;
        triangleSemiPerimeter = (triangleSide1 + triangleSide2 + triangleSide3) / 2;
        return triangleSemiPerimeter;
    }
    //Implement the area() method based on formula: Area = √(s * (s - side1) * (s - side2) * (s - side3))
    @Override
    public double area()
    {
        double triangleArea;
        double s = semiPerimeter();
        triangleArea = Math.sqrt(s * (s - triangleSide1) * (s - triangleSide2) * (s - triangleSide3));
        return triangleArea;
    }

    @Override
    public String toString()
    {
        String triangleToString;
        triangleToString = "TRIANGLE\nTriangle with sides: " + triangleSide1 + ", " + triangleSide2 + " and " + triangleSide3;
        return triangleToString;
    }
}
