package org.sergiolozanoprofe.util;

import org.junit.jupiter.api.Test;
import org.sergiolozanoprofe.model.OperationType;

import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    @Test
    void testParseIntValido() {
        int result = InputParser.parseInt("42");
        assertEquals(42, result);
    }

    @Test
    void testParseIntConEspacios() {
        int result = InputParser.parseInt("   7   ");
        assertEquals(7, result);
    }

    @Test
    void testParseIntNulo() {
        assertThrows(NumberFormatException.class, () -> {
            InputParser.parseInt(null);
        });
    }

    @Test
    void testParseIntInvalido() {
        NumberFormatException ex = assertThrows(NumberFormatException.class, () -> {
            InputParser.parseInt("abc");
        });

        assertTrue(ex.getMessage().contains("No es un entero válido"));
    }

    @Test
    void testParseOperationAdd() {
        OperationType op = InputParser.parseOperation("+");
        assertEquals(OperationType.ADD, op);
    }

    @Test
    void testParseOperationSubtract() {
        OperationType op = InputParser.parseOperation("-");
        assertEquals(OperationType.SUBTRACT, op);
    }

    @Test
    void testParseOperationMultiply() {
        OperationType op = InputParser.parseOperation("*");
        assertEquals(OperationType.MULTIPLY, op);
    }

    @Test
    void testParseOperationDivide() {
        OperationType op = InputParser.parseOperation("/");
        assertEquals(OperationType.DIVIDE, op);
    }
}


