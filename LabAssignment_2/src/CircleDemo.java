/*
This program will demonstrate the Circle class by asking the user for circle's radius, creating a circle's object,
then report the circle’s area, diameter, and circumference.

Written by: An Nguyen
Date: 02/17/2025
 */

import java.util.Scanner;

public class CircleDemo
{
    public static void main(String[] args)
    {
        Circle circle1;
        double radius;

        Scanner keyboard = new Scanner(System.in);
        //scan user input for radius
        System.out.println("WELCOME TO ALL ABOUT CIRCLE PROGRAM");
        System.out.println("===================================");
        System.out.println("This program will help user to calculate circle's area, diameter, and circumference.");
        System.out.print("Please enter the radius of the circle: ");
        radius = keyboard.nextDouble();

        // Create a Circle instance named circle1
        circle1 = new Circle(radius);
        //Display circle's radius, circle's area, circle's diameter, circle's circumference
        System.out.printf("The circle's radius is: %.2f\n", circle1.getRadius());
        System.out.printf("The circle's area is: %.2f\n", circle1.getArea());
        System.out.printf("The circle's diameter is: %.2f\n", circle1.getDiameter());
        System.out.printf("The circle's circumference is: %.2f\n", circle1.getCircumference());

    }
}
