package org.sergiolozanoprofe.util;

import org.junit.jupiter.api.Test;
import org.sergiolozanoprofe.model.OperationType;

import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    @Test
    void parseInt_validNumber() {
        int result = InputParser.parseInt(" 5 ");
        assertEquals(5, result);
    }

    @Test
    void parseInt_nullInput() {
        assertThrows(NumberFormatException.class, () -> {
            InputParser.parseInt(null);
        });
    }

    @Test
    void parseInt_invalidNumber() {
        assertThrows(NumberFormatException.class, () -> {
            InputParser.parseInt("abc");
        });
    }

    @Test
    void parseOperation_validOperation() {
        OperationType op = InputParser.parseOperation("+");
        assertEquals(OperationType.ADD, op);
    }

    @Test
    void parseOperation_invalidOperation() {
        assertThrows(IllegalArgumentException.class, () -> {
            InputParser.parseOperation("?");
        });
    }
}
