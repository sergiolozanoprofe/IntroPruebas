package org.sergiolozanoprofe.util;

import org.junit.jupiter.api.Test;
import org.sergiolozanoprofe.model.OperationType;

import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    @Test
    void parseInt() {
        assertEquals(10, InputParser.parseInt("10"));
        assertEquals(5, InputParser.parseInt(" 5 "));
        assertThrows(NumberFormatException.class, () -> InputParser.parseInt("abc"));
        assertThrows(NumberFormatException.class, () -> InputParser.parseInt(null));
    }

    @Test
    void parseOperation() {
        assertEquals(OperationType.ADD, InputParser.parseOperation("+"));
        assertEquals(OperationType.SUBTRACT, InputParser.parseOperation("-"));
    }
}
