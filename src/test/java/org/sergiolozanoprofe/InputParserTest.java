package org.sergiolozanoprofe;

import org.junit.jupiter.api.Test;
import org.sergiolozanoprofe.util.InputParser;
import org.sergiolozanoprofe.model.OperationType;

import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    @Test
    void testParseIntNumeroPositivo() {
        int result = InputParser.parseInt("25");
        assertEquals(25, result);
    }

    @Test
    void testParseIntNumeroNegativo() {
        int result = InputParser.parseInt("-15");
        assertEquals(-15, result);
    }

    @Test
    void testParseIntCero() {
        int result = InputParser.parseInt("0");
        assertEquals(0, result);
    }

    @Test
    void testParseIntConEspacios() {
        int result = InputParser.parseInt("  42  ");
        assertEquals(42, result);
    }

    @Test
    void testParseIntTextoInvalidoLanzaExcepcion() {
        NumberFormatException exception = assertThrows(NumberFormatException.class, () -> {
            InputParser.parseInt("abc");
        });
        assertTrue(exception.getMessage().contains("No es un entero válido"));
    }

    @Test
    void testParseIntCadenaVaciaLanzaExcepcion() {
        assertThrows(NumberFormatException.class, () -> {
            InputParser.parseInt("");
        });
    }

    @Test
    void testParseIntNullLanzaExcepcion() {
        NumberFormatException exception = assertThrows(NumberFormatException.class, () -> {
            InputParser.parseInt(null);
        });
        assertTrue(exception.getMessage().contains("Entrada nula"));
    }

    @Test
    void testParseIntDecimalLanzaExcepcion() {
        assertThrows(NumberFormatException.class, () -> {
            InputParser.parseInt("3.14");
        });
    }

    @Test
    void testParseOperationSuma() {
        OperationType result = InputParser.parseOperation("+");
        assertEquals(OperationType.ADD, result);
    }

    @Test
    void testParseOperationResta() {
        OperationType result = InputParser.parseOperation("-");
        assertEquals(OperationType.SUBTRACT, result);
    }

    @Test
    void testParseOperationMultiplicacion() {
        OperationType result = InputParser.parseOperation("*");
        assertEquals(OperationType.MULTIPLY, result);
    }

    @Test
    void testParseOperationDivision() {
        OperationType result = InputParser.parseOperation("/");
        assertEquals(OperationType.DIVIDE, result);
    }

    @Test
    void testParseOperationInvalidaLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> {
            InputParser.parseOperation("&");
        });
    }
}