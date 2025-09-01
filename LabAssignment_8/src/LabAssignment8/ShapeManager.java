/*
•	Write a class ShapeManager that:
    -	Accepts a list of Shape objects.
    -	Provides methods to:
    -	Calculate and display the total area of all shapes.
    -	Calculate and display the total perimeter of all shapes.
    -	Display information about all shapes (using polymorphism).
    -	Make sure that the program handles all shapes using the Shape type.
 */

import java.util.List;

public class ShapeManager
{
    protected List<Shape> shapes;
    // Constructor accept list of Shape objects
    public ShapeManager(List<Shape> shapes)
    {
        this.shapes = shapes;
    }
    //Calculate and display the total area of all shapes.
    public void shapeArea()
    {
        double totalArea;
        totalArea = 0;
        for (Shape shape : shapes)
        {
            totalArea += shape.area(); //polymorphic call
        }
        System.out.println("Total Of All Shape Area: " + totalArea);
    }

    //Calculate and display the total perimeter of all shapes.
    public void shapePerimeter()
    {
        double totalPerimeter;
        totalPerimeter = 0;
        for (Shape shape : shapes)
        {
            totalPerimeter += shape.perimeter(); //polymorphic call
        }
        System.out.println("Total Of All Shape Perimeter: " + totalPerimeter);
    }

    // Display information about all shapes (using polymorphism).
    public void displayAllShapes()
    {
        for(Shape shape : shapes)
        {
            System.out.println(shape.toString());
            System.out.println("Area: " + shape.area());
            System.out.println("Perimeter: " + shape.perimeter());
            System.out.println();
        }
    }

}
