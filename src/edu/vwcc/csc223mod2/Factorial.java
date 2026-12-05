package edu.vwcc.csc223mod2;

/**
 * WORKED EXAMPLE. This class is complete. Read it and use it as a model.
 *
 * Adapted from Gaddis, section 15.2.
 */
public class Factorial {

    /**
     * Finds n factorial: the product of the whole numbers from 1 to n.
     *
     * @param n a number from 0 to 12 (13 factorial is too big for an int)
     * @return n factorial, which is 1 when n is 0
     */
    public static int factorial(int n) {
        if (n == 0) {
            // Base case: 0 factorial is 1, so no more calls are needed.
            return 1;
        } else {
            // Recursive case: n factorial is n times (n - 1) factorial.
            return n * factorial(n - 1);
        }
    }
}
