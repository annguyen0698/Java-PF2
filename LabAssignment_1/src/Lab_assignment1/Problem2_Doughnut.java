/*
- This program will prompt user for a number of doughnuts they wish to purchase and then display the total price.
- 1 single doughnut costs $1.00 and a dozen doughnuts cost $7.99

- Written by: An Nguyen
- Date: 01/29/2025
*/

import java.util.Scanner;

public class Problem2_Doughnut
{
    public static void main(String[] args)
    {
        int numberOfDoughnuts;
        int dozenOfDoughnuts;
        int numSingleDoughnuts;
        double totalPrice;

        // Display welcome message and prices
        System.out.println("WELCOME TO DOUGHNUT SHOP!");
        System.out.println("-----------------");
        System.out.println("Doughnut Price: ");
        System.out.println("\t - One Doughnut Price: $1.00");
        System.out.println("\t - A Dozen Doughnuts Price: $7.99");

        Scanner keyboard = new Scanner(System.in);
        System.out.print("Please enter how many doughnuts you would like to buy: ");
        numberOfDoughnuts = keyboard.nextInt();
        System.out.println("-----------------");

        // Calculate number of dozen and number of single doughnuts
        dozenOfDoughnuts = numberOfDoughnuts / 12;
        numSingleDoughnuts = numberOfDoughnuts % 12;

        // Calculate price of all doughnuts and print out
        totalPrice = dozenOfDoughnuts * 7.99 + numSingleDoughnuts * 1.00;
        System.out.println("Total price of " +  numberOfDoughnuts + " doughnuts is $" + totalPrice);
        System.out.println("THANK YOU FOR SHOPPING WITH US!");
    }
}
