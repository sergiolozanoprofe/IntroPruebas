package org.sergiolozanoprofe.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {

    private final CalculatorService calculatorService = new CalculatorService();

    @Test
    void testAdd() {
        assertEquals(5.0, calculatorService.add(2, 3));
    }

    @Test
    void testSubtract() {
        assertEquals(2.0, calculatorService.subtract(5, 3));
    }

    @Test
    void testMultiply() {
        assertEquals(12.0, calculatorService.multiply(4, 3));
    }

    @Test
    void testDivide() {
        assertEquals(5.0, calculatorService.divide(10, 2));
    }

    @Test
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> {
            calculatorService.divide(10, 0);
        });
    }
}