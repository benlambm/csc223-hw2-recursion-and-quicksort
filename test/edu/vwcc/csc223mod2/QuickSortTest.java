package edu.vwcc.csc223mod2;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.Timeout.ThreadMode;

/**
 * Tests for your partition and doQuickSort methods. They fail until you
 * write them. The partition tests come first, because doQuickSort needs a
 * working partition method.
 *
 * A StackOverflowError means doQuickSort keeps calling itself and never
 * reaches its base case. A test that runs longer than 2 seconds is stopped
 * and fails. That almost always means a loop that never ends.
 */
@Timeout(value = 2, threadMode = ThreadMode.SEPARATE_THREAD)
class QuickSortTest {

    // ---------- partition ----------

    @Test
    void partitionPutsThePivotBetweenSmallerAndLargerValues() {
        // The array the Module 2 lesson traces.
        int[] values = {41, 12, 50, 23, 7, 34, 18};
        int pivotPoint = QuickSort.partition(values, 0, 6);
        assertPartitioned(values, 0, 6, pivotPoint);
    }

    @Test
    void partitionKeepsTheSameValues() {
        int[] values = {41, 12, 50, 23, 7, 34, 18};
        QuickSort.partition(values, 0, 6);

        // Whatever order they are in now, the same seven values must be there.
        int[] sortedCopy = values.clone();
        Arrays.sort(sortedCopy);
        assertArrayEquals(new int[] {7, 12, 18, 23, 34, 41, 50}, sortedCopy);
    }

    @Test
    void partitionWorksOnOnlyPartOfTheArray() {
        int[] values = {9, 8, 41, 12, 50, 23, 7, 1, 0};
        int pivotPoint = QuickSort.partition(values, 2, 6);
        assertPartitioned(values, 2, 6, pivotPoint);

        // The elements outside subscripts 2 to 6 must not move.
        assertTrue(values[0] == 9 && values[1] == 8 && values[7] == 1 && values[8] == 0,
                "partition changed an element outside the range 2 to 6: "
                        + Arrays.toString(values));
    }

    @Test
    void partitionWorksOnTwoElements() {
        int[] outOfOrder = {2, 1};
        assertPartitioned(outOfOrder, 0, 1, QuickSort.partition(outOfOrder, 0, 1));

        int[] inOrder = {1, 2};
        assertPartitioned(inOrder, 0, 1, QuickSort.partition(inOrder, 0, 1));
    }

    @Test
    void partitionWorksWithRepeatedValues() {
        int[] values = {5, 3, 5, 1, 5, 3};
        int pivotPoint = QuickSort.partition(values, 0, 5);
        assertPartitioned(values, 0, 5, pivotPoint);
    }

    // ---------- doQuickSort ----------

    @Test
    void doQuickSortSortsOnlyTheRangeItIsGiven() {
        int[] values = {9, 8, 41, 12, 50, 23, 7, 1, 0};
        QuickSort.doQuickSort(values, 2, 6);
        assertArrayEquals(new int[] {9, 8, 7, 12, 23, 41, 50, 1, 0}, values);
    }

    @Test
    void doQuickSortLeavesARangeOfOneOrZeroElementsAlone() {
        int[] values = {3, 1, 2};
        QuickSort.doQuickSort(values, 1, 1);
        QuickSort.doQuickSort(values, 2, 1);
        assertArrayEquals(new int[] {3, 1, 2}, values);
    }

    // ---------- quickSort, which calls your doQuickSort ----------

    @Test
    void sortsTheArrayFromTheLesson() {
        int[] values = {41, 12, 50, 23, 7, 34, 18};
        QuickSort.quickSort(values);
        assertArrayEquals(new int[] {7, 12, 18, 23, 34, 41, 50}, values);
    }

    @Test
    void leavesASortedArrayInOrder() {
        int[] values = {1, 2, 3, 4, 5};
        QuickSort.quickSort(values);
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, values);
    }

    @Test
    void sortsAnArrayInReverseOrder() {
        int[] values = {5, 4, 3, 2, 1};
        QuickSort.quickSort(values);
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, values);
    }

    @Test
    void keepsRepeatedValues() {
        int[] values = {3, 1, 3, 2, 1};
        QuickSort.quickSort(values);
        assertArrayEquals(new int[] {1, 1, 2, 3, 3}, values);
    }

    @Test
    void sortsNegativeValues() {
        int[] values = {0, -5, 3, -1};
        QuickSort.quickSort(values);
        assertArrayEquals(new int[] {-5, -1, 0, 3}, values);
    }

    @Test
    void sortsTwoElements() {
        int[] values = {2, 1};
        QuickSort.quickSort(values);
        assertArrayEquals(new int[] {1, 2}, values);
    }

    @Test
    void worksOnAnArrayWithOneElement() {
        int[] values = {42};
        QuickSort.quickSort(values);
        assertArrayEquals(new int[] {42}, values);
    }

    @Test
    void worksOnAnEmptyArray() {
        int[] values = {};
        QuickSort.quickSort(values);
        assertArrayEquals(new int[] {}, values);
    }

    @Test
    void sortsOneThousandShuffledValues() {
        // Fill the array with the numbers 0 to 999 in a scrambled order.
        int[] values = new int[1000];
        int[] expected = new int[1000];
        for (int index = 0; index < 1000; index++) {
            values[index] = (index * 37) % 1000;
            expected[index] = index;
        }

        QuickSort.quickSort(values);
        assertArrayEquals(expected, values);
    }

    /**
     * Checks the result of a partition: the pivot is inside the range, no
     * value before it is larger, and no value after it is smaller.
     */
    private static void assertPartitioned(int[] values, int start, int end, int pivotPoint) {
        assertTrue(pivotPoint >= start && pivotPoint <= end,
                "partition returned " + pivotPoint + ", which is outside the range "
                        + start + " to " + end);

        int pivot = values[pivotPoint];

        for (int index = start; index < pivotPoint; index++) {
            assertTrue(values[index] <= pivot,
                    "the value " + values[index] + " at subscript " + index
                            + " is before the pivot " + pivot + " but is larger than it: "
                            + Arrays.toString(values));
        }

        for (int index = pivotPoint + 1; index <= end; index++) {
            assertTrue(values[index] >= pivot,
                    "the value " + values[index] + " at subscript " + index
                            + " is after the pivot " + pivot + " but is smaller than it: "
                            + Arrays.toString(values));
        }
    }
}
