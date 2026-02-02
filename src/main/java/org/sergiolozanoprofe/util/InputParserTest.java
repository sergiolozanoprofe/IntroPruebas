package org.sergiolozanoprofe.util;

import org.junit.jupiter.api.Test;
import org.sergiolozanoprofe.model.OperationType;
import org.sergiolozanoprofe.util.InputParser;
import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    // ---------- parseInt ----------

    @Test
    void parseInt_validNumber() {
        int result = InputParser.parseInt("123");
        assertEquals(123, result);
    }

    @Test
    void parseInt_validNumberWithSpaces() {
        int result = InputParser.parseInt("  42 ");
        assertEquals(42, result);
    }

    @Test
    void parseInt_negativeNumber() {
        int result = InputParser.parseInt("-7");
        assertEquals(-7, result);
    }

    @Test
    void parseInt_IllegalArgumentsException(){
        NumberFormatException ex = assertThrows(
                NumberFormatException.class,
                () -> InputParser.parseInt(null)
        );
        assertEquals("Entrada Nula", ex.getMessage());
    }

    @Test
    void parseInt_IllegalArgumentException() {
        NumberFormatException ex = assertThrows(
                NumberFormatException.class,
                () -> InputParser.parseInt("abc")
        );
        assertFalse(ex.getMessage().contains("No es un entero válido"));
    }




    // ---------- parseOperation ----------

    @Test
    void parseOperation_addition() {
        assertEquals(OperationType.ADD, InputParser.parseOperationType("+"));
    }

    @Test
    void parseOperation_subtraction() {
        assertEquals(OperationType.SUBTRACT, InputParser.parseOperationType("-"));
    }

    @Test
    void parseOperation_multiplication() {
        assertEquals(OperationType.MULTIPLY, InputParser.parseOperationType("*"));
    }

    @Test
    void parseOperation_division() {
        assertEquals(OperationType.DIVIDE, InputParser.parseOperationType("/"));
    }

    @Test
    void parseOperation_invalidOperationThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> InputParser.parseOperation("x")); // ← nombre correcto
    }

}
