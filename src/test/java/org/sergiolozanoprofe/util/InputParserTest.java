package org.sergiolozanoprofe.util;

import org.junit.jupiter.api.Test;
import org.sergiolozanoprofe.model.OperationType;

import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {


    // TESTS DE parseInt
    @Test
    void parseInt_numeroValido() {
        int result = InputParser.parseInt("10");
        assertEquals(10, result);
    }

    @Test
    void parseInt_conEspacios() {
        int result = InputParser.parseInt("   7  ");
        assertEquals(7, result);
    }

    @Test
    void parseInt_numeroNegativo() {
        int result = InputParser.parseInt("-5");
        assertEquals(-5, result);
    }

    @Test
    void parseInt_textoInvalido_lanzaExcepcion() {
        NumberFormatException exception = assertThrows(
                NumberFormatException.class,
                () -> InputParser.parseInt("abc")
        );
        assertTrue(exception.getMessage().contains("No es un entero válido"));
    }

    @Test
    void parseInt_null_lanzaExcepcion() {
        NumberFormatException exception = assertThrows(
                NumberFormatException.class,
                () -> InputParser.parseInt(null)
        );
        assertEquals("Entrada nula", exception.getMessage());
    }

    // test de parceOperation
    @Test
    void parseOperation_add() {
        OperationType op = InputParser.parseOperation("+");
        assertEquals(OperationType.ADD, op);
    }

    @Test
    void parseOperation_subtract() {
        OperationType op = InputParser.parseOperation("-");
        assertEquals(OperationType.SUBTRACT, op);
    }

    @Test
    void parseOperation_multiply() {
        OperationType op = InputParser.parseOperation("*");
        assertEquals(OperationType.MULTIPLY, op);
    }

    @Test
    void parseOperation_divide() {
        OperationType op = InputParser.parseOperation("/");
        assertEquals(OperationType.DIVIDE, op);
    }

    @Test
    void parseOperation_invalida_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> InputParser.parseOperation("x"));
    }
}