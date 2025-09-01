/*
This program will find and return the second-largest element in the array.
Method (findSecondLargest[int] nums) will take an integer array num and returns the second largest element in the array
If the array has fewer than two elements, return -1
Write a main method that tests the function on three different array

Written by: An Nguyen
Date: 04/18/2025
 */

import java.util.Arrays;

public class FindSecondLargest
{
    public static int findSecondLargest(int[] nums)
    {
        if (nums.length < 2)
        {
            return (-1);
        }

        //Sort the array
        Arrays.sort(nums);

        // Find the largest number in the array
        int largestNumber = nums[nums.length-1];

        //Find the second largest
        for (int index = nums.length -2; index >= 0; index--)
        {
            if (nums[index] < largestNumber)
            {
                return nums[index];
            }
        }
        return (-1);
    }

    public static void main(String[] args)
    {
        int[] array1 = {5, 5, 4, 2, 1};
        int[] array2 = {5, 5, 5};
        int[] array3 = {2};
        // Display three arrays and find the second largest number of array
        System.out.println("Array 1: " + Arrays.toString(array1));
        System.out.println("Second largest number of array 1: " + findSecondLargest(array1));
        System.out.println();

        System.out.println("Array 2: " + Arrays.toString(array2));
        System.out.println("Second largest number of array 2: " + findSecondLargest(array2));
        System.out.println();

        System.out.println("Array 3: " + Arrays.toString(array3));
        System.out.println("Second largest number of array 3: " + findSecondLargest(array3));

    }
}

