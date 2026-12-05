package edu.vwcc.csc223mod2;

/**
 * YOUR TASK. Write the recursive binary search algorithm.
 */
public class RecursiveBinarySearch {

    /**
     * Searches a whole sorted array for a value. This method is complete.
     * It starts the recursion with the first and last subscripts, so the
     * caller does not have to pass them.
     *
     * @param array the array to search, sorted in ascending order
     * @param value the value to search for
     * @return the subscript of an element that holds the value, or -1 if the
     *         value is not in the array
     */
    public static int search(int[] array, int value) {
        return binarySearch(array, 0, array.length - 1, value);
    }

    /**
     * Searches part of a sorted array for a value, using recursion. Each
     * call tests the middle element of the range, then calls this method
     * again on the half that could still hold the value.
     *
     * @param array the array to search, sorted in ascending order
     * @param first the subscript of the first element in the search range
     * @param last the subscript of the last element in the search range
     * @param value the value to search for
     * @return the subscript of an element that holds the value, or -1 if the
     *         value is not in the range
     */
    public static int binarySearch(int[] array, int first, int last, int value) {
        // TODO: replace the next line with your code
        throw new UnsupportedOperationException("binarySearch is not written yet");
    }
}
