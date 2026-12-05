package edu.vwcc.csc223mod2;

/**
 * WORKED EXAMPLE. This class is complete. Read it and use it as a model.
 *
 * Adapted from Gaddis, section 15.3.
 */
public class Fibonacci {

    /**
     * Finds a number in the Fibonacci series: 0, 1, 1, 2, 3, 5, 8, 13, ...
     * After the first two, each number is the sum of the two before it.
     *
     * @param n the position in the series, counting from 0
     * @return the number at position n
     */
    public static int fib(int n) {
        if (n == 0) {
            // First base case.
            return 0;
        } else if (n == 1) {
            // Second base case.
            return 1;
        } else {
            // Recursive case: the sum of the two numbers before this one.
            return fib(n - 1) + fib(n - 2);
        }
    }
}
