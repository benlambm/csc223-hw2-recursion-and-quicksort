package edu.vwcc.csc223mod2;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests for the worked example Fibonacci. They pass on a fresh copy.
 */
class FibonacciTest {

    @Test
    void positionZeroIsTheFirstBaseCase() {
        assertEquals(0, Fibonacci.fib(0));
    }

    @Test
    void positionOneIsTheSecondBaseCase() {
        assertEquals(1, Fibonacci.fib(1));
    }

    @Test
    void positionTwoIsTheFirstRecursiveCase() {
        assertEquals(1, Fibonacci.fib(2));
    }

    @Test
    void findsTheFirstTenNumbersFromTheGaddisExample() {
        int[] series = new int[10];
        for (int n = 0; n < 10; n++) {
            series[n] = Fibonacci.fib(n);
        }
        assertArrayEquals(new int[] {0, 1, 1, 2, 3, 5, 8, 13, 21, 34}, series);
    }

    @Test
    void findsTheNumberAtPositionTwenty() {
        assertEquals(6765, Fibonacci.fib(20));
    }
}
