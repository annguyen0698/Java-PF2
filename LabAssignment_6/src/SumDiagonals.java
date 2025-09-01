import java.util.Arrays;

/*
This program will be given a square matrix (2D Array) of size nxn where each element is an integer
This program will write a method that calculates and returns the sum of the two diagonals of the matrix.
Two diagonals are:
1. Primary Diagonal: This diagonal runs from the top-left to the bottom-right of the matrix.
For example, in a matrix A, the primary diagonal elements are A[0][0], A[0][1],A[2][2],..,A[n-1][n-1]
2/ Second diagonal: This diagonal runs from the top-right to the bottom-left of the matrix.
For example, in a matrix A, the secondary diagonal elements are A[0][n-1], A[1][n-2],.A[n-1][0].

Requirements:
1.	Implement a method sumDiagonals(int[][] matrix) that takes a square matrix as an argument and returns the sum of the elements in both diagonals.
2.	Assume the matrix is always square, i.e., it has the same number of rows and columns.
3.	If the matrix has only one row or one column, the diagonals will overlap (in such cases, count the diagonal element only once).
4.	Test  method by writing a main method that defines a square matrix, passes it to the sumDiagonals method and outputs the results

Written by: An Nguyen
Date: 04/18/2025

 */
public class SumDiagonals
{
    public static int sumDiagonals(int[][] matrix)
    {
        int sum = 0;
        int numOfRow = matrix.length;
        int middleIndex;

        for (int rowIndex = 0; rowIndex < numOfRow; rowIndex++)
        {
            // Primary Diagonal: diagonal runs from the top-left to the bottom-right of the matrix.
            sum += matrix[rowIndex][rowIndex];
            // Second diagonal: diagonal runs from the top-right to the bottom-left of the matrix.
            sum += matrix[rowIndex][numOfRow - 1 - rowIndex];
        }

        // If the matrix has only one row or one column, the diagonals will overlap (in such cases, count the diagonal element only once).
        if(numOfRow % 2 != 0)
        {
            middleIndex = numOfRow / 2;
            sum -= matrix[middleIndex][middleIndex];
        }
        return sum;
    }

    public static void main(String[] args)
    {
        int[][] matrix1 =
        {
                {1, 1, 1},
                {2, 2, 2},
                {3, 3, 3}
        };
        //Display matrix 1 and the sum of matrix diagonals
        System.out.println("Matrix 1: ");
        for (int[] row : matrix1)
        {
            System.out.println(Arrays.toString(row));
        }
        System.out.println("Sum of matrix 1 diagonals: " + sumDiagonals(matrix1));
        System.out.println();

        int[][] matrix2 =
        {
                {1, 2},
                {3, 4}
        };
        // Display matrix 2 and the sum of matrix diagonals
        System.out.println("Matrix 2: ");
        for (int[] row : matrix2)
        {
            System.out.println(Arrays.toString(row));
        }
        System.out.println("Sum of matrix 2 diagonals: " + sumDiagonals(matrix2));
        System.out.println();

        int[][] matrix3 =
                {
                        {1},
                };
        // Display matrix 3 and the sum of matrix diagonals
        System.out.println("Matrix 3: ");
        for (int[] row : matrix3)
        {
            System.out.println(Arrays.toString(row));
        }
        System.out.println("Sum of matrix 3 diagonals: " + sumDiagonals(matrix3));

    }
}
