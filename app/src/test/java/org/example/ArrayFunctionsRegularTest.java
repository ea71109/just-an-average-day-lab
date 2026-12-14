package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ArrayFunctionsRegularTest {
    @Test
    public void regularFunctionsWithPositiveNumsTest()
    {
        int[] nums = {10, 2, 35, 4, 19};
        assertEquals(2, ArrayFunctionsRegular.findMin(nums));
        assertEquals(35, ArrayFunctionsRegular.findMax(nums));
        assertEquals(70, ArrayFunctionsRegular.calculateSum(nums));
        assertEquals(14.0, ArrayFunctionsRegular.calculateAverage(nums));
    }

    @Test
    public void testLoopMethodsWithNegatives()
    {
        int[] nums = {-15, -3, -22, 0, 5};
        assertEquals(-22, ArrayFunctionsRegular.findMin(nums));
        assertEquals(5, ArrayFunctionsRegular.findMax(nums));
        assertEquals(-35, ArrayFunctionsRegular.calculateSum(nums));
        assertEquals(-7.0, ArrayFunctionsRegular.calculateAverage(nums));
    }
}
