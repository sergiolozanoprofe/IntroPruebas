package org.sergiolozanoprofe.service;

import org.junit.jupiter.api.Test;
import org.sergiolozanoprofe.model.OperationType;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {

    private final CalculatorService service = new CalculatorService();

    @Test
    void compute() {
        assertEquals(5.0, service.compute(2, OperationType.ADD, 3));
        assertEquals(1.0, service.compute(3, OperationType.SUBTRACT, 2));
        assertEquals(6.0, service.compute(2, OperationType.MULTIPLY, 3));
        assertEquals(2.0, service.compute(6, OperationType.DIVIDE, 3));
    }

    @Test
    void add() {
        assertEquals(4.0, service.add(2, 2));
    }

    @Test
    void subtract() {
        assertEquals(1.0, service.subtract(3, 2));
    }

    @Test
    void multiply() {
        assertEquals(6.0, service.multiply(2, 3));
    }

    @Test
    void divide() {
        assertEquals(2.0, service.divide(6, 3));
        assertThrows(ArithmeticException.class, () -> service.divide(5, 0));
    }
}
