/*
This program will write a temperature class that will hold a temperature in Fahrenheit and provide methods
to get the temperature in Fahrenheit, Celsius, and Kelvin.
- Written by: An Nguyen
- Date: 02/14/2025
 */
import java.util.Scanner;

public class TemperatureDemo
{
     public static void main(String[] args)
     {
         Temperature temp;
         double fahrenheit;

         //scan user input
         Scanner keyboard = new Scanner(System.in);
         System.out.println("WELCOME TO THE TEMPERATURE DEMO PROGRAM");
         System.out.print("Enter the temperature in Fahrenheit: ");
         fahrenheit = keyboard.nextDouble();

         // Create a Temperature instance named temp
         temp = new Temperature(fahrenheit);

         //Display Fahrenheit temperature
         System.out.printf("Temperature in Fahrenheit: %.2f\n", temp.getFahrenheit());

         //Display Celsius temperature
         System.out.printf("Temperature in Celsius: %.2f\n", temp.getCelsius());

         //Display Kelvin temperature
         System.out.printf("Temperature in Kelvin: %.2f\n", temp.getKelvin());
     }
}
