import java.util.Scanner;

public class RestaurantChooser
{
    public static void main(String[] args)
    {
        boolean isVegetarian, isVegan, isGlutenFree;

        Scanner keyboard = new Scanner(System.in);
        System.out.println("WELCOME TO RESTAURANT SUGGESTION PROGRAM!");
        System.out.println("(This program will help you to determine what restaurant is the most suitable for your party)");
        System.out.println("----------------------------------------");
        System.out.println("Please answer the following question by typing \"yes\" or \"no\"");
        System.out.print("1. Is any member of your party vegetarian? (yes/no): ");
        isVegetarian = keyboard.next().trim().equalsIgnoreCase("yes");
        System.out.print("2. Is any member of your party vegan? (yes/no): ");
        isVegan = keyboard.next().trim().equalsIgnoreCase("yes");
        System.out.print("3. Does any member of your party need a gluten-free option? (yes/no): ");
        isGlutenFree = keyboard.next().trim().equalsIgnoreCase("yes");
        System.out.println("----------------------------------------");
        System.out.println("Restaurant recommendation based on your preference: ");

        // No dietary restriction
        if (!isVegetarian && !isVegan && !isGlutenFree)
        {
            System.out.println("Joe's Gourmet Burgers");
        }
        // Vegetarian
        else if (isVegetarian && !isVegan && !isGlutenFree)
        {
            System.out.println("Main Street Pizza Company");
            System.out.println("Corner Café");
            System.out.println("Mama’s Fine Italian");
            System.out.println("The Chef’s Kitchen");
        }
        // Vegan OR Vegan and Vegetarian OR Vegan and Gluten Free OR Vegan, Vegetarian and Gluten-Free
        else if (isVegan)
        {
            System.out.println("Corner Café");
            System.out.println("The Chef’s Kitchen");
        }
        // Gluten-free or Vegetarian and Gluten-free
        else
        {
            System.out.println("Main Street Pizza Company");
            System.out.println("Corner Café");
            System.out.println("The Chef’s Kitchen");
        }
    }
}


