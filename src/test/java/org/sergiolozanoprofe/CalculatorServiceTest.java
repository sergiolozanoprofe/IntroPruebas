package org.sergiolozanoprofe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.sergiolozanoprofe.service.CalculatorService;
import org.sergiolozanoprofe.model.OperationType;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {

    private CalculatorService calculator;

    @BeforeEach
    void setUp() {
        calculator = new CalculatorService();
    }

    // Tests para el método compute()
    @Test
    void testComputeSumaPositivos() {
        double result = calculator.compute(5, OperationType.ADD, 3);
        assertEquals(8.0, result);
    }

    @Test
    void testComputeSumaNegativos() {
        double result = calculator.compute(-5, OperationType.ADD, -3);
        assertEquals(-8.0, result);
    }

    @Test
    void testComputeSumaCero() {
        double result = calculator.compute(5, OperationType.ADD, 0);
        assertEquals(5.0, result);
    }

    @Test
    void testComputeRestaNormal() {
        double result = calculator.compute(5, OperationType.SUBTRACT, 3);
        assertEquals(2.0, result);
    }

    @Test
    void testComputeRestaResultadoNegativo() {
        double result = calculator.compute(3, OperationType.SUBTRACT, 5);
        assertEquals(-2.0, result);
    }

    @Test
    void testComputeMultiplicacionPositivos() {
        double result = calculator.compute(4, OperationType.MULTIPLY, 3);
        assertEquals(12.0, result);
    }

    @Test
    void testComputeMultiplicacionPorCero() {
        double result = calculator.compute(5, OperationType.MULTIPLY, 0);
        assertEquals(0.0, result);
    }

    @Test
    void testComputeMultiplicacionNegativos() {
        double result = calculator.compute(-4, OperationType.MULTIPLY, 3);
        assertEquals(-12.0, result);
    }

    @Test
    void testComputeDivisionNormal() {
        double result = calculator.compute(10, OperationType.DIVIDE, 2);
        assertEquals(5.0, result);
    }

    @Test
    void testComputeDivisionDecimal() {
        double result = calculator.compute(10, OperationType.DIVIDE, 3);
        assertEquals(3.3333333333333335, result, 0.0001);
    }

    @Test
    void testComputeDivisionPorCeroLanzaExcepcion() {
        assertThrows(ArithmeticException.class, () -> {
            calculator.compute(10, OperationType.DIVIDE, 0);
        });
    }

    // Tests para métodos individuales
    @Test
    void testAddMetodoDirecto() {
        double result = calculator.add(5, 3);
        assertEquals(8.0, result);
    }

    @Test
    void testSubtractMetodoDirecto() {
        double result = calculator.subtract(5, 3);
        assertEquals(2.0, result);
    }

    @Test
    void testMultiplyMetodoDirecto() {
        double result = calculator.multiply(4, 3);
        assertEquals(12.0, result);
    }

    @Test
    void testDivideMetodoDirecto() {
        double result = calculator.divide(10, 2);
        assertEquals(5.0, result);
    }

    @Test
    void testDivideMetodoDirectoPorCero() {
        assertThrows(ArithmeticException.class, () -> {
            calculator.divide(10, 0);
        });
    }
}