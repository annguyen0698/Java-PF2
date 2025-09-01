public class Circle
{
    private double radius;
    private final double PI = 3.14159;

    //Constructor: Accepts the radius of the circle as an argument.
    public Circle(double radius)
    {
        this.radius = radius;
    }

    //setRadius: A mutator method for the radius field
    public void setRadius(double radius)
    {
        this.radius = radius;
    }

    //getRadius: An accessor method for the radius field.
    public double getRadius()
    {
        return radius;
    }
    //getArea: Returns the area of the circle, which is calculated as: PI * radius * radius
    public double getArea()
    {
        double area = PI * radius * radius;
        return area;
    }
    //getDiameter: Returns the diameter of the circle, which is calculated as: radius * 2
    public double getDiameter()
    {
        double diameter = 2 * radius;
        return diameter;
    }
    //getCircumference: Returns the circumference of the circle, which is calculated as: 2 * PI * radius
    public double getCircumference()
    {
        double circumference = 2 * PI * radius;
        return circumference;
    }
}
