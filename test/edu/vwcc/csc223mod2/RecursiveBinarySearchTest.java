package edu.vwcc.csc223mod2;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.Timeout.ThreadMode;

/**
 * Tests for your binarySearch method. They fail until you write it.
 *
 * A StackOverflowError means the method keeps calling itself and never
 * reaches a base case. A test that runs longer than 2 seconds is stopped
 * and fails.
 */
@Timeout(value = 2, threadMode = ThreadMode.SEPARATE_THREAD)
class RecursiveBinarySearchTest {

    // Eight sorted values, the same ones the Module 2 lesson traces.
    private static final int[] SORTED = {4, 11, 19, 26, 35, 48, 57, 63};

    @Test
    void findsTheValueFromTheLesson() {
        assertEquals(6, RecursiveBinarySearch.binarySearch(SORTED, 0, 7, 57));
    }

    @Test
    void returnsMinusOneForTheMissingValueFromTheLesson() {
        assertEquals(-1, RecursiveBinarySearch.binarySearch(SORTED, 0, 7, 50));
    }

    @Test
    void findsTheFirstElement() {
        assertEquals(0, RecursiveBinarySearch.binarySearch(SORTED, 0, 7, 4));
    }

    @Test
    void findsTheLastElement() {
        assertEquals(7, RecursiveBinarySearch.binarySearch(SORTED, 0, 7, 63));
    }

    @Test
    void findsEveryValueInTheArray() {
        for (int index = 0; index < SORTED.length; index++) {
            assertEquals(index,
                    RecursiveBinarySearch.binarySearch(SORTED, 0, 7, SORTED[index]));
        }
    }

    @Test
    void returnsMinusOneWhenTheValueIsLowerThanEveryElement() {
        assertEquals(-1, RecursiveBinarySearch.binarySearch(SORTED, 0, 7, 1));
    }

    @Test
    void returnsMinusOneWhenTheValueIsHigherThanEveryElement() {
        assertEquals(-1, RecursiveBinarySearch.binarySearch(SORTED, 0, 7, 99));
    }

    @Test
    void returnsMinusOneWhenTheRangeIsEmpty() {
        // first is greater than last, so there is nothing to search.
        assertEquals(-1, RecursiveBinarySearch.binarySearch(SORTED, 5, 4, 48));
    }

    @Test
    void searchesOnlyTheRangeItIsGiven() {
        // 57 is at subscript 6, which is outside the range 0 to 3.
        assertEquals(-1, RecursiveBinarySearch.binarySearch(SORTED, 0, 3, 57));
        assertEquals(6, RecursiveBinarySearch.binarySearch(SORTED, 4, 7, 57));
        assertEquals(-1, RecursiveBinarySearch.binarySearch(SORTED, 4, 7, 11));
    }

    @Test
    void worksOnAnArrayWithOneElement() {
        int[] numbers = {5};
        assertEquals(0, RecursiveBinarySearch.binarySearch(numbers, 0, 0, 5));
        assertEquals(-1, RecursiveBinarySearch.binarySearch(numbers, 0, 0, 6));
    }

    @Test
    void findsValuesInTheGaddisArray() {
        int[] numbers = {101, 142, 147, 189, 199, 207, 222, 234, 289, 296,
                         310, 319, 388, 394, 417, 429, 447, 521, 536, 600};
        assertEquals(0, RecursiveBinarySearch.binarySearch(numbers, 0, 19, 101));
        assertEquals(12, RecursiveBinarySearch.binarySearch(numbers, 0, 19, 388));
        assertEquals(19, RecursiveBinarySearch.binarySearch(numbers, 0, 19, 600));
        assertEquals(-1, RecursiveBinarySearch.binarySearch(numbers, 0, 19, 300));
    }

    @Test
    void searchStartsTheRecursionForTheWholeArray() {
        assertEquals(3, RecursiveBinarySearch.search(SORTED, 26));
        assertEquals(-1, RecursiveBinarySearch.search(SORTED, 27));
    }

    @Test
    void searchReturnsMinusOneForAnEmptyArray() {
        int[] empty = {};
        assertEquals(-1, RecursiveBinarySearch.search(empty, 5));
    }

    @Test
    void doesNotChangeTheArray() {
        int[] numbers = {4, 11, 19, 26, 35};
        RecursiveBinarySearch.binarySearch(numbers, 0, 4, 26);
        assertArrayEquals(new int[] {4, 11, 19, 26, 35}, numbers);
    }
}
