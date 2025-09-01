/*
This program will use StringBuilder to efficiently perform the string manipulation:
It will write a function that processes a string in the following manner:
- Reverse the entire string.
- Remove all vowels(a, e, i, o, u in both lower case and uppercase)
- Replace all the spaces with underscores("_")

Written by: An Nguyen
Date: 05/01/2025
 */
import java.util.Scanner;

public class StringBuilderDemo
{
    public static String reverseString(String sentence)
    {
        int reversedIndex;     // Holds index for looping through the reversed sentence characters
        int reversedLen;        // Holds length of the sentence
        String vowels = "aeiou";  // Holds vowel characters as a string

        // Build a new reversed sentence with sentence from user input
        StringBuilder reversedSentence = new StringBuilder(sentence);
        reversedSentence.reverse();
        // Built the processed result
        StringBuilder result = new StringBuilder();

        reversedLen = reversedSentence.length();
        //Loop through each character in the sentence
        for(reversedIndex = 0; reversedIndex < reversedLen; reversedIndex++)
        {
            char reversedChar = reversedSentence.charAt(reversedIndex);
            char lowerChar = Character.toLowerCase(reversedChar);   // To skip all vowels including upper and lower case
            // Skip all the vowels including upper case and lower case
            if (vowels.indexOf(lowerChar) != -1)
            {
                continue;
            }
            // Replace space with underscore
            if (reversedChar == ' ')
            {
                result.append('_');
            }
            // Add to the result if char is not space or vowels
            else
            {
                result.append(reversedChar);
            }
        }
        return result.toString();
    }

    public static void main(String[] args)
    {
        String sentence;        //Holds user input
        String reverseSentence; //Holds the reverse sentence of user input

        // Prompt user to enter a sentence and create a Scanner to read user input
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Please enter a sentence: ");
        sentence = keyboard.nextLine();
        // Display the reversed sentence
        reverseSentence = reverseString(sentence);
        System.out.println("Reversed Sentence: " + reverseSentence);

    }
}
