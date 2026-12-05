package edu.vwcc.csc223mod2;

/**
 * YOUR TASK. Write the two methods that do the work of the quicksort
 * algorithm: partition and doQuickSort.
 */
public class QuickSort {

    /**
     * Sorts an array in ascending order. This method is complete. It starts
     * the recursion with the first and last subscripts.
     *
     * @param array the array to sort
     */
    public static void quickSort(int[] array) {
        doQuickSort(array, 0, array.length - 1);
    }

    /**
     * Sorts part of an array in ascending order, using recursion. When the
     * range holds two or more elements, it partitions the range, then calls
     * this method again on the sublist before the pivot and on the sublist
     * after the pivot.
     *
     * @param array the array to sort
     * @param start the subscript of the first element in the range
     * @param end the subscript of the last element in the range
     */
    public static void doQuickSort(int[] array, int start, int end) {
        // TODO: replace the next line with your code
        throw new UnsupportedOperationException("doQuickSort is not written yet");
    }

    /**
     * Picks a pivot value in part of an array and rearranges that part
     * around it. Afterward, every value less than the pivot is before it,
     * and every value greater than or equal to the pivot is after it.
     *
     * @param array the array to partition
     * @param start the subscript of the first element in the range
     * @param end the subscript of the last element in the range
     * @return the subscript where the pivot value ends up
     */
    public static int partition(int[] array, int start, int end) {
        // TODO: replace the next line with your code
        throw new UnsupportedOperationException("partition is not written yet");
    }

    /**
     * Swaps two elements of an array. This method is complete.
     *
     * @param array the array that holds the two elements
     * @param a the subscript of one element
     * @param b the subscript of the other element
     */
    public static void swap(int[] array, int a, int b) {
        int temp = array[a];
        array[a] = array[b];
        array[b] = temp;
    }
}
