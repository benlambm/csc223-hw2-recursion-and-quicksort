package edu.vwcc.csc223mod2;

/**
 * WORKED EXAMPLE. This class is complete. Read it and use it as a model.
 *
 * Adapted from Gaddis, section 15.3.
 */
public class RangeSum {

    /**
     * Adds up the elements of an array from one subscript through another.
     *
     * @param array the array that holds the values
     * @param start the subscript of the first element to add
     * @param end the subscript of the last element to add
     * @return the sum of the elements from start through end, or 0 if start
     *         is greater than end
     */
    public static int rangeSum(int[] array, int start, int end) {
        if (start > end) {
            // Base case: the range is empty, so its sum is 0.
            return 0;
        } else {
            // Recursive case: the first element plus the sum of the rest.
            return array[start] + rangeSum(array, start + 1, end);
        }
    }
}
