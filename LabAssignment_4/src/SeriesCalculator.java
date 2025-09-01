/**
 * This program will write a loop that lets the user enter a series of integer.
 * The user should enter -99 to signal the end of series.
 * After all the number have been entered, the program should display the largest and smallest number entered
 * Written by: An Nguyen
 * Date: 03/20/2025
 **/

import java.util.Scanner;

public class SeriesCalculator
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);
        int number;                     // store entered number from user
        int max = Integer.MIN_VALUE;    // assign max with the smallest value from the beginning
        int min = Integer.MAX_VALUE;    // assign min with the largest value from the beginning

        System.out.println("Please enter series of numbers (integers), enter -99 to end: ");
        number = keyboard.nextInt();

        while(number != -99)
        {
            // max = the current number if it larger
            if (number > max)
            {
                max = number;
            }
            // min = the current number if it smaller
            if (number < min)
            {
                min = number;
            }
            // Move to next int
            number = keyboard.nextInt();
        }

        // Display error if no number was entered before -99
        if (max == Integer.MIN_VALUE && min == Integer.MAX_VALUE)
        {
            System.out.println("Invalid input");
        }
        // Display largest and smallest number
        else
        {
            System.out.println("Largest number in your series is: " + max);
            System.out.println("Smallest number in your series is: " + min);
        }
    }
}
