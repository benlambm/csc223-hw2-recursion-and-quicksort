package edu.vwcc.csc223mod2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests for the worked example Gcd. They pass on a fresh copy.
 */
class GcdTest {

    @Test
    void findsTheGreatestCommonDivisor() {
        assertEquals(7, Gcd.gcd(49, 28));
    }

    @Test
    void worksWhenTheSmallerNumberIsFirst() {
        assertEquals(4, Gcd.gcd(8, 12));
    }

    @Test
    void returnsOneWhenNothingElseDividesBoth() {
        assertEquals(1, Gcd.gcd(17, 5));
    }

    @Test
    void returnsTheNumberWhenBothAreTheSame() {
        assertEquals(9, Gcd.gcd(9, 9));
    }

    @Test
    void reachesTheBaseCaseOnTheFirstCall() {
        assertEquals(10, Gcd.gcd(100, 10));
    }
}
