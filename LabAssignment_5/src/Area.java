public class Area
{
    // method calculate area of a circle accept 1 parameter as int.
    public static double calculateArea(int radius)
    {
        return Math.PI * Math.pow(radius,2);
    }
    // method calculate area of a rectangle accept 2 parameters: 1 int and 1 int
    public static double calculateArea(int width, int length)
    {
        return width * length;
    }
    // method calculate the area of a cylinder accept 2 parameters: 1 int and 1 double
    public static double calculateArea(int radius, double height)
    {
        return Math.PI * radius * height;
    }
}
