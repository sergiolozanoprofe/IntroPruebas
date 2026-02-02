package org.sergiolozanoprofe.service;

import org.junit.jupiter.api.Test;
import org.sergiolozanoprofe.model.OperationType;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {

    @Test
    void computeADD() {
        CalculatorService calculator = new CalculatorService();
        double resultado = calculator.compute(2, OperationType.ADD,3);
        assertEquals(5,resultado);
    }

    @Test
    void computeSUBSTRACT() {
        CalculatorService calculator = new CalculatorService();
        double resultado = calculator.compute(3, OperationType.SUBTRACT,2);
        assertEquals(1,resultado);
    }


    @Test
    void computeMULT() {
        CalculatorService calculator = new CalculatorService();
        double resultado = calculator.compute(2, OperationType.MULTIPLY,3);
        assertEquals(6,resultado);
    }


    @Test
    void computeDIV() {
        CalculatorService calculator = new CalculatorService();
        double resultado = calculator.compute(6, OperationType.DIVIDE,3);
        assertEquals(2,resultado);
    }


    @Test
    void addPOS() {
        CalculatorService calculator = new CalculatorService();
        double resultado = calculator.add(4, 2);
        assertEquals(6, resultado);
    }

    @Test
    void addNEG() {
        CalculatorService calculator = new CalculatorService();
        double resultado = calculator.add(-2, -3);
        assertEquals(-5, resultado);
    }

    @Test
    void addMIX() {
        CalculatorService calculator = new CalculatorService();
        double resultado = calculator.add(-2, 3);
        assertEquals(1, resultado);
    }

    @Test
    void subtractPOS() {
        CalculatorService calculator = new CalculatorService();
        double resultado = calculator.subtract(3, 2);
        assertEquals(1, resultado);
    }

    @Test
    void subtractNEG() {
        CalculatorService calculator = new CalculatorService();
        double resultado = calculator.subtract(-3, -2);
        assertEquals(-1, resultado);
    }

    @Test
    void subtractMIX() {
        CalculatorService calculator = new CalculatorService();
        double resultado = calculator.subtract(-3, 2);
        assertEquals(-5, resultado);
    }

    @Test
    void multiplyPOS() {
        CalculatorService calculator = new CalculatorService();
        double resultado = calculator.multiply(3, 4);
        assertEquals(12, resultado);
    }

    @Test
    void multiplyNEG() {
        CalculatorService calculator = new CalculatorService();
        double resultado = calculator.multiply(-3, -4);
        assertEquals(12, resultado);
    }
    @Test
    void multiplyMIX() {
        CalculatorService calculator = new CalculatorService();
        double resultado = calculator.multiply(-3, 4);
        assertEquals(-12, resultado);
    }

    @Test
    void dividePOS() {
        CalculatorService calculator = new CalculatorService();
        double resultado = calculator.divide(8, 4);
        assertEquals(2, resultado);
    }

    @Test
    void divideNEG() {
        CalculatorService calculator = new CalculatorService();
        double resultado = calculator.divide(-8, -4);
        assertEquals(2, resultado);
    }

    @Test
    void divideMIX() {
        CalculatorService calculator = new CalculatorService();
        double resultado = calculator.divide(-8, 4);
        assertEquals(-2, resultado);
    }
}