/*
This program will define a that defines a shape of each type (Circle, Rectangle, and Triangle)
adds them to a ShapeManager object and then calls each of the methods on the shape object.

Written by: An Nguyen
Date : 05/06/2025
 */
import java.util.List;
import java.util.ArrayList;
public class ShapeDemo
{
    public static void main(String[] args)
    {
        //Create shapes
        Shape circle1 = new Circle(4.0);
        Shape rectangle1 = new Rectangle(2.0, 3.0);
        Shape triangle1 = new Triangle(3.0, 4.0, 5.0);

        //Create list of shape and add all the created shape to the list
        List<Shape> shapeList = new ArrayList<>();
        shapeList.add(circle1);
        shapeList.add(rectangle1);
        shapeList.add(triangle1);

        //Create object of Class Shape Manager and use shapeList as argument
        ShapeManager shapeManager1 = new ShapeManager(shapeList);

        //Display results
        shapeManager1.displayAllShapes();
        System.out.println("TOTAL SHAPE SUMMARY");
        shapeManager1.shapeArea();
        shapeManager1.shapePerimeter();
    }
}
