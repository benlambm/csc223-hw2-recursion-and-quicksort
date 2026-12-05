package edu.vwcc.csc223mod2;

/**
 * WORKED EXAMPLE. This class is complete. Read it and use it as a model.
 *
 * Adapted from Gaddis, section 15.3.
 */
public class Gcd {

    /**
     * Finds the greatest common divisor of two numbers: the largest number
     * that divides both of them with no remainder.
     *
     * @param x a positive number
     * @param y another positive number
     * @return the greatest common divisor of x and y
     */
    public static int gcd(int x, int y) {
        if (x % y == 0) {
            // Base case: y divides x evenly, so y is the answer.
            return y;
        } else {
            // Recursive case: y and the remainder have the same answer.
            return gcd(y, x % y);
        }
    }
}
