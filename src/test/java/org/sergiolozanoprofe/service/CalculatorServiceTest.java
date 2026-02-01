package org.sergiolozanoprofe.service;

import org.junit.jupiter.api.Test;
import org.sergiolozanoprofe.model.OperationType;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {

    @Test
    void add() {
        CalculatorService service = new CalculatorService();
        double result = service.add(2, 3);
        assertEquals(5.0, result);
    }

    @Test
    void subtract() {
        CalculatorService service = new CalculatorService();
        double result = service.subtract(5, 2);
        assertEquals(3.0, result);
    }

    @Test
    void multiply() {
        CalculatorService service = new CalculatorService();
        double result = service.multiply(4, 3);
        assertEquals(12.0, result);
    }

    @Test
    void divide() {
        CalculatorService service = new CalculatorService();
        double result = service.divide(10, 2);
        assertEquals(5.0, result);
    }

    @Test
    void divideByZeroThrowsException() {
        CalculatorService service = new CalculatorService();
        assertThrows(ArithmeticException.class, () -> service.divide(10, 0));
    }

    @Test
    void compute() {
        CalculatorService service = new CalculatorService();
        double result = service.compute(2, OperationType.ADD, 3);
        assertEquals(5.0, result);
    }
}

