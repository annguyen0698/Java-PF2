/*
This program will ask the user to enter a pocket number,and displays whether the pocket is green, red, or black.
an error message will be sent if the user enters a number that is outside the range of 0 through 30.

Written by: An Nguyen
Date: 03/05/2025
 */

import java.util.Scanner;
public class RouletteDemo
{
    public static void main(String[] args)
    {
        String pocketNumber;
        Scanner keyboard = new Scanner(System.in);
        // Prompt user to enter pocket number
        System.out.print("Enter a roulette pocket number: ");
        // Accept pocket number as a string
        pocketNumber = keyboard.nextLine();
        // convert pocketNumber into integer and store in variable pocketNumtoTest
        int pocketNumToTest = Integer.parseInt(pocketNumber);
        if (pocketNumToTest < 0 || pocketNumToTest > 36)
        {
            System.out.println("Invalid Pocket Number!");       // display error message if input number out of range (0-36)
        }
        else
        {
            RoulettePocket pocket1 = new RoulettePocket(pocketNumber);
            System.out.println("Pocket color: " + pocket1.getPocketColor());
        }
    }
}