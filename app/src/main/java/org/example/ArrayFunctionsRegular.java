package org.example;

public class ArrayFunctionsRegular {
    public static int findMin(int[] nums)
    {
        if (nums == null || nums.length ==0)
        {
            throw new IllegalArgumentException("Array can't be empty");
        }
        int min = nums[0];
        for (int i = 0; i < nums.length; i++)
        {
            if (nums[i] < min)
            {
                min = nums[i];
            }
        }
        return min;
    }

    public static int findMax(int[] nums)
    {
        if (nums == null || nums.length ==0)
        {
            throw new IllegalArgumentException("Array can't be empty");
        }
        int max = nums[0];
        for (int i = 0; i < nums.length; i++)
        {
            if (nums[i] > max)
            {
                max = nums[i];
            }
        }
        return max;
    }

    public static int calculateSum(int[] nums)
    {
        if (nums == null || nums.length == 0)
        {
            return 0;
        }
        int sum = 0;
        for (int num: nums)
        {
            sum += num;
        }
        return sum;
    }

    public static double calculateAverage(int[] nums)
    {
        if (nums == null || nums.length == 0)
        {
            return 0;
        }
        return (double) calculateSum(nums) / nums.length;
    }
}
