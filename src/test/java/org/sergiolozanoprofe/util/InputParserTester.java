package org.sergiolozanoprofe.util;

import org.junit.jupiter.api.Test;
import org.sergiolozanoprofe.model.OperationType;

import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    // parseInt tests
    @Test
    void testParseIntValid() {
        assertEquals(42, InputParser.parseInt("42"));
        assertEquals(-7, InputParser.parseInt("-7"));
    }

    @Test
    void testParseIntWithSpaces() {
        assertEquals(15, InputParser.parseInt("   15  "));
    }

    @Test
    void testParseIntInvalidFormat() {
        assertThrows(NumberFormatException.class, () -> InputParser.parseInt("abc"));
        assertThrows(NumberFormatException.class, () -> InputParser.parseInt("12.3"));
    }

    @Test
    void testParseIntNull() {
        assertThrows(NumberFormatException.class, () -> InputParser.parseInt(null));
    }

    // parseOperation tests
    @Test
    void testParseOperationSymbols() {
        assertEquals(OperationType.ADD, InputParser.parseOperation("+"));
        assertEquals(OperationType.SUBTRACT, InputParser.parseOperation("-"));
        assertEquals(OperationType.MULTIPLY, InputParser.parseOperation("*"));
        assertEquals(OperationType.DIVIDE, InputParser.parseOperation("/"));
    }

    @Test
    void testParseOperationWords() {
        assertEquals(OperationType.ADD, InputParser.parseOperation("add"));
        assertEquals(OperationType.ADD, InputParser.parseOperation("suma"));
        assertEquals(OperationType.SUBTRACT, InputParser.parseOperation("subtract"));
        assertEquals(OperationType.SUBTRACT, InputParser.parseOperation("resta"));
        assertEquals(OperationType.MULTIPLY, InputParser.parseOperation("multiply"));
        assertEquals(OperationType.MULTIPLY, InputParser.parseOperation("multiplica"));
        assertEquals(OperationType.DIVIDE, InputParser.parseOperation("divide"));
        assertEquals(OperationType.DIVIDE, InputParser.parseOperation("division"));
    }

    @Test
    void testParseOperationInvalid() {
        assertThrows(IllegalArgumentException.class, () -> InputParser.parseOperation("?"));
        assertThrows(IllegalArgumentException.class, () -> InputParser.parseOperation("hola"));
    }

    @Test
    void testParseOperationNull() {
        assertThrows(IllegalArgumentException.class, () -> InputParser.parseOperation(null));
    }
}