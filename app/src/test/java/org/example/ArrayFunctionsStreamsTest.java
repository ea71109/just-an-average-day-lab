package org.example;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ArrayFunctionsStreamsTest
{
    @Test
    public void testStreamMethodsStandard() {
        int[] nums = {10, 2, 35, 4, 19};
        assertEquals(2, ArrayFunctionsStreams.findMinStream(nums));
        assertEquals(35, ArrayFunctionsStreams.findMaxStream(nums));
        assertEquals(70, ArrayFunctionsStreams.calculateSumStream(nums));
        assertEquals(14.0, ArrayFunctionsStreams.calculateAverageStream(nums), 0.0001);
    }

    @Test
    public void testStreamMethodsSingleElement() {
        int[] single = {42};
        assertEquals(42, ArrayFunctionsStreams.findMinStream(single));
        assertEquals(42, ArrayFunctionsStreams.findMaxStream(single));
        assertEquals(42, ArrayFunctionsStreams.calculateSumStream(single));
        assertEquals(42.0, ArrayFunctionsStreams.calculateAverageStream(single), 0.0001);
    }
}
