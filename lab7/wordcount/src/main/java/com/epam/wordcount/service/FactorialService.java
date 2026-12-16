package com.epam.wordcount.service;

import java.math.BigInteger;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.IntStream;

// Факториал
public class FactorialService {

    private static final BinaryOperator<BigInteger> MULTIPLY = (first, second) -> first.multiply(second);

    public static final Function<Integer, BigInteger> FACTORIAL = n -> {
        if (n == null || n < 0) {
            throw new IllegalArgumentException("Factorial is defined for non-negative numbers: " + n);
        }
        return IntStream.rangeClosed(2, n)
                .mapToObj(BigInteger::valueOf)
                .reduce(BigInteger.ONE, MULTIPLY);
    };

    public BigInteger factorial(int number) {
        return FACTORIAL.apply(number);
    }
}
