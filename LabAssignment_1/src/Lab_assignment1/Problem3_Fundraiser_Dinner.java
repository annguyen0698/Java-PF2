/*
- This program will prompt users to enter number of adult's meal and child's meal
- Display the total money collected for adult's meal, children's meal, and all meals

- Written by: An Nguyen
- Date: 01/29/2025
 */

import java.util.Scanner;

public class Problem3_Fundraiser_Dinner
{
    public static void main(String[] args)
    {
        final double ADULT_MEAL_PRICE = 12;
        final double CHILD_MEAL_PRICE = 7;
        int numAdultMeals;
        int numChildMeals;
        double totalAdultMealPrice;
        double totalChildMealPrice;
        double totalPrice;

        // Display welcome message and prices
        System.out.println("WELCOME TO HUNTINGTON BOYS AND GIRLS CLUB FUNDRAISER DINNER");
        System.out.println("----------------------------");
        System.out.println("Prices: ");
        System.out.printf("\t - Adult's meal: $%.2f%n", ADULT_MEAL_PRICE);
        System.out.printf("\t - Child's meal: $%.2f%n", CHILD_MEAL_PRICE);
        Scanner keyboard = new Scanner(System.in);

        // Prompt user to enter number of adult and child's meals
        System.out.print("Please enter number of adult's meals: ");
        numAdultMeals = keyboard.nextInt();

        System.out.print("Please enter number of child's meals: ");
        numChildMeals = keyboard.nextInt();

        // Calculate price of each meal category = number of input meal * price
        totalAdultMealPrice = numAdultMeals * ADULT_MEAL_PRICE;
        totalChildMealPrice = numChildMeals * CHILD_MEAL_PRICE;

        // Calculate total price
        totalPrice = totalAdultMealPrice + totalChildMealPrice;

        // Display final prices
        System.out.println("----------------------------");
        System.out.printf("Total Adult's Meals Price: $%.2f%n", totalAdultMealPrice);
        System.out.printf("Total Child's Meals Price: $%.2f%n", totalChildMealPrice);
        System.out.printf("Total price: $%.2f%n", totalPrice);
        System.out.println("THANK YOU");
    }
}
