package org.sergiolozanoprofe.service;

import org.junit.jupiter.api.Test;
import org.sergiolozanoprofe.model.OperationType;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {

    @Test
    void testAdd() {
        CalculatorService service = new CalculatorService();
        double result = service.add(2, 3);
        assertEquals(5.0, result);
    }

    @Test
    void testSubtract() {
        CalculatorService service = new CalculatorService();
        double result = service.subtract(5, 3);
        assertEquals(2.0, result);
    }

    @Test
    void testMultiply() {
        CalculatorService service = new CalculatorService();
        double result = service.multiply(4, 5);
        assertEquals(20.0, result);
    }

    @Test
    void testDivide() {
        CalculatorService service = new CalculatorService();
        double result = service.divide(10, 2);
        assertEquals(5.0, result);
    }

    @Test
    void testDivideByZero() {
        CalculatorService service = new CalculatorService();
        assertThrows(ArithmeticException.class, () -> {
            service.divide(10, 0);
        });
    }

    @Test
    void testComputeAdd() {
        CalculatorService service = new CalculatorService();
        double result = service.compute(2, OperationType.ADD, 3);
        assertEquals(5.0, result);
    }

    @Test
    void testComputeSubtract() {
        CalculatorService service = new CalculatorService();
        double result = service.compute(5, OperationType.SUBTRACT, 3);
        assertEquals(2.0, result);
    }

    @Test
    void testComputeMultiply() {
        CalculatorService service = new CalculatorService();
        double result = service.compute(4, OperationType.MULTIPLY, 5);
        assertEquals(20.0, result);
    }

    @Test
    void testComputeDivide() {
        CalculatorService service = new CalculatorService();
        double result = service.compute(10, OperationType.DIVIDE, 2);
        assertEquals(5.0, result);
    }
}