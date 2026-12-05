package edu.vwcc.csc223mod2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests for the worked example RangeSum. They pass on a fresh copy.
 */
class RangeSumTest {

    // The array from the Gaddis example.
    private static final int[] NUMBERS = {1, 2, 3, 4, 5, 6, 7, 8, 9};

    @Test
    void addsTheRangeFromTheGaddisExample() {
        assertEquals(18, RangeSum.rangeSum(NUMBERS, 2, 5));
    }

    @Test
    void addsTheWholeArray() {
        assertEquals(45, RangeSum.rangeSum(NUMBERS, 0, 8));
    }

    @Test
    void addsARangeOfOneElement() {
        assertEquals(5, RangeSum.rangeSum(NUMBERS, 4, 4));
    }

    @Test
    void returnsZeroForAnEmptyRange() {
        assertEquals(0, RangeSum.rangeSum(NUMBERS, 5, 4));
    }

    @Test
    void addsNegativeValues() {
        int[] numbers = {-3, 7, -2, 10};
        assertEquals(12, RangeSum.rangeSum(numbers, 0, 3));
    }
}
