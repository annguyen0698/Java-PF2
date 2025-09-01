/*
This program will calculate the areas of the following geometric shapes:
- Circles
- Rectangles
- Cylinders
- The three methods are to be overloaded, they have same name but different parameter list.

--Written by: An Nguyen
--Date: 04/03/2025
 */
public class AreaDemo
{
    public static void main(String[] args)
    {
        double circle;
        double rectangle;
        double cylinder;

        circle = Area.calculateArea(5);
        rectangle = Area.calculateArea(3, 4);
        cylinder = Area.calculateArea(3,4.0);
        // Display area of circle
        System.out.printf("Area of circle: %.2f", circle);
        System.out.println();
        // Display area of rectangle
        System.out.printf("Area of rectangle: %.2f", rectangle);
        System.out.println();
        // Display area of cylinder
        System.out.printf("Area of cylinder: %.2f", cylinder);
        System.out.println();
    }
}
