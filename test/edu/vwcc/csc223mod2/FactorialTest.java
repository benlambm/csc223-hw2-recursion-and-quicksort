package edu.vwcc.csc223mod2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests for the worked example Factorial. They pass on a fresh copy.
 */
class FactorialTest {

    @Test
    void zeroFactorialIsOne() {
        assertEquals(1, Factorial.factorial(0));
    }

    @Test
    void oneFactorialIsOne() {
        assertEquals(1, Factorial.factorial(1));
    }

    @Test
    void findsFourFactorialFromTheLesson() {
        assertEquals(24, Factorial.factorial(4));
    }

    @Test
    void findsFiveFactorial() {
        assertEquals(120, Factorial.factorial(5));
    }

    @Test
    void findsTheLargestFactorialThatFitsInAnInt() {
        assertEquals(479001600, Factorial.factorial(12));
    }
}
