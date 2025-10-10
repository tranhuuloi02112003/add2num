package org.example.add2num;

public record Step(
        int step,
        int digit1,
        int digit2,
        int carryIn,
        int sum,
        int resultDigit,
        int carryOut,
        String partial
) {}