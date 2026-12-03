package com.example;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CalculatorTest {

    @Test
    public void testAddTwoNumbers() {
        assertEquals(5, Calculator.add_two_numbers(2, 3));
    }
}