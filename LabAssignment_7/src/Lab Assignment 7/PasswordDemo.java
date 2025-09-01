/*
This program will develop a software package for an online shopping site that requires users to enter their own passwords.
The user's password need to meet the following criteria:
- The password should be at least six characters long.
- The password should contain at least one upper case and at least one lowercase letter.
- The password should have at least one digit.

This program will display a message to indicate whether the password is valid or not
Written by: An Nguyen
Date: 04/29/2025
 */
import java.util.Scanner;

public class PasswordDemo
{
    public static void main(String[] args)
    {
        String usersPassword;                           // Holds userPassword

        // Prompt user to enter password and Scan to read user input
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Please enter your new password: ");
        usersPassword = keyboard.nextLine();

        // Call passwordChecking and assign the result to isValid variable
        boolean isValid = PasswordVerifier.passwordChecking(usersPassword);
        // Display the result to user
        if (isValid == true)
        {
            System.out.println("Password is valid!");
        }

        keyboard.close();
    }
}
