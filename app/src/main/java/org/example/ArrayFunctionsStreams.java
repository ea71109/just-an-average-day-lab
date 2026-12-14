package org.example;
import java.util.Arrays;

public class ArrayFunctionsStreams {

    public static int findMinStream(int[] nums)
    {
        return Arrays.stream(nums)
                .min()
                .orElseThrow(() -> new IllegalArgumentException("Array can't be empty"));
    }

    public static int findMaxStream(int[] nums)
    {
        return Arrays.stream(nums)
                .max()
                .orElseThrow(() -> new IllegalArgumentException("Array can't be empty"));
    }

    public static int calculateSumStream(int[] nums)
    {
        return Arrays.stream(nums).sum();
    }

    public static double calculateAverageStream(int[] nums)
    {
        return Arrays.stream(nums)
                .average()
                .orElseThrow(() -> new IllegalArgumentException("Array can't be empty"));
    }
}
