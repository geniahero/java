package com.epam.wordcount.service;

import static org.junit.Assert.assertEquals;

import java.math.BigInteger;

import org.junit.Test;

public class FactorialServiceTest {

    private final FactorialService service = new FactorialService();

    @Test
    public void factorialOfZeroAndOneShouldBeOne() {
        assertEquals(BigInteger.ONE, service.factorial(0));
        assertEquals(BigInteger.ONE, service.factorial(1));
    }

    @Test
    public void shouldCalculateSmallFactorials() {
        assertEquals(BigInteger.valueOf(2), service.factorial(2));
        assertEquals(BigInteger.valueOf(120), service.factorial(5));
        assertEquals(BigInteger.valueOf(3628800), service.factorial(10));
    }

    @Test
    public void shouldCalculateFactorialBeyondLongRange() {
        assertEquals(new BigInteger("2432902008176640000"), service.factorial(20));
        assertEquals(new BigInteger("15511210043330985984000000"), service.factorial(25));
    }

    @Test
    public void lambdaShouldBeUsableDirectly() {
        assertEquals(BigInteger.valueOf(24), FactorialService.FACTORIAL.apply(4));
    }

    @Test(expected = IllegalArgumentException.class)
    public void negativeNumberShouldBeRejected() {
        service.factorial(-1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void nullShouldBeRejected() {
        FactorialService.FACTORIAL.apply(null);
    }
}
