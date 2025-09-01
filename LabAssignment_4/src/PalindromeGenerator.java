
/*
* This program will generate a symmetric "palindrome" pattern of numbers for a given positive integer n
* the program should print a pattern in which the numbers mirror around the center, and each line contains integers
* from 1 to the current line number and then back down to 1
*    -> number of lines = n
*    -> number of numbers in 1 row will always an odd number since the first line is 1
*       and number of numbers in one row will be = line number*2 - 1
*    -> the middle number in each row will equal the line number
*
* Written by: An Nguyen
* Date: 03/20/2025
*/

import java.util.Scanner;
public class PalindromeGenerator
{
    public static void main(String[] ars)
    {
        int numberOfRow;        // Number of row
        int rowNumber;          // Current row number
        int num;                // Number in one row
        Scanner keyboard = new Scanner(System.in);
        do
        {
            System.out.print("Please enter a number from 1 to 9: ");
            numberOfRow = keyboard.nextInt();
            // Display error if user enter number not from 1 to 9
            if (numberOfRow < 1 || numberOfRow > 9)
            {
                System.out.println("Invalid input! Try again");
            }
        }
        while (numberOfRow < 1 || numberOfRow > 9);

        //Outer loop to print each row
        for (rowNumber = 1; rowNumber <= numberOfRow; rowNumber++)
        {
            // Inner loop to print increase number from 1 to row number in the current row
           for (num = 1; num <= rowNumber; num++)
           {
               System.out.print(num);
           }
           // Continue to print decrease number in the current row
           for (num = rowNumber -1; num >= 1; num--)
           {
               System.out.print(num);
           }
           // Move to next line
            System.out.println();
        }
        keyboard.close();
    }
}
