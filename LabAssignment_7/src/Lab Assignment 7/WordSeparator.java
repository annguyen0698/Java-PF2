/*
This program will accept user input a sentence in which all the words are run together
, first character of each word is upper case, then convert the sentence to a string in which:
- The words are separated by spaces
- Only the first word starts with an upper case letter

Written by: An Nguyen
Date: 05/01/2025
 */
import java.util.Scanner;

public class WordSeparator
{
    public static void main(String[] args)
    {
        String sentence;        // Holds user input
        int sentenceLen;        // Holds length of the input string
        int sentenceIndex;      // Holds index for looping through characters of the input string

        // Ask user to enter sentence and create a Scanner to read user input
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Please enter a sentence with no spaces, each word starts with an upper case letter: ");
        sentence = keyboard.nextLine();

        StringBuilder newSentence = new StringBuilder();    //Build the new sentence
        sentenceLen = sentence.length();
        //Loop through each character in the sentence
        for(sentenceIndex = 0; sentenceIndex < sentenceLen; sentenceIndex++)
        {
            char ch = sentence.charAt(sentenceIndex);

            //Check if current char is upper case, add a space and put it in lower case (accept the first character)
            if(Character.isUpperCase(ch))
            {
               if (sentenceIndex != 0)
               {
                   newSentence.append(" ");
                   newSentence.append(Character.toLowerCase(ch));
               }
               else
               {
                   // Add the first character in the original form
                   newSentence.append(ch);
               }
            }
            else
            {
                // Add the character if it's not uppercase
                newSentence.append(ch);
            }
        }
        //Display the new sentence
        System.out.println("New sentence: " + newSentence.toString());
    }

}
