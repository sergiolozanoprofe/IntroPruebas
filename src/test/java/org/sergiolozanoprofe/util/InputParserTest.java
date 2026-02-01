package org.sergiolozanoprofe.util;

import org.junit.jupiter.api.Test;
import org.sergiolozanoprofe.model.OperationType;

import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    @Test
    void parseInt() {
        int result = InputParser.parseInt("5");
        assertEquals(5, result);
    }

    @Test
    void parseOperation() {
        OperationType op = InputParser.parseOperation("+");
        assertEquals(OperationType.ADD, op);
    }
}
