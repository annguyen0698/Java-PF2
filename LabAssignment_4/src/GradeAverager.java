import java.util.Scanner; // Needed for the Scanner
import java.io.*;         // Needed for the File and IOException

/*
 *  This program reads student grades from a text file, calculates the average grade for each student
 *  ,and writes the results to an output file
 *
 *  Written by: An Nguyen
 *  Date: 03/19/2025
 *
 */

public class GradeAverager
{
    public static void main(String[] args)
    {
        String filePath = "./src/";
        String inFileName = "grades.txt";
        String outFileName = "averages.txt";
        String studentName;
        int numOfGrades;
        double average;
        double sum;

        try
        {
            //Open the input file for reading
            File inFile = new File(filePath + inFileName);
            Scanner inFileScanner = new Scanner(inFile);

            //Open the output file for writing
            PrintWriter outFile = new PrintWriter(filePath + outFileName);

            while (inFileScanner.hasNext()) //Read lines from the input file until no more are left
            {
                numOfGrades = inFileScanner.nextInt();         //Read number of grades in the beginning of line
                sum = 0; //reset after each student
                for (int grade = 0; grade < numOfGrades; grade++) {
                    sum += inFileScanner.nextInt();
                }
                average = sum / numOfGrades;
                studentName = inFileScanner.nextLine().trim();

                // Write to outfile
                outFile.printf("%s: %.2f%n", studentName, average);
            }
            //close file
            inFileScanner.close();
            outFile.close();
        }
        catch (FileNotFoundException e)
        {
            System.out.println("Error: Input file not Found!"); //print out file error
        }
    }
}