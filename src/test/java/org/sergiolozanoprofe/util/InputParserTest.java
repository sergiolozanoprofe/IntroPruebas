package org.sergiolozanoprofe.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    @Test
    void parseIntNull() {
        NumberFormatException excepcion = assertThrows(
                NumberFormatException.class,
                () -> InputParser.parseInt(null)
        );

        assertEquals("Entrada nula", excepcion.getMessage());
    }

    @Test
    void parseIntValid() {
        int result = InputParser.parseInt("10");
        assertEquals(10, result);
    }

    @Test
    void parseIntNotValid() {
        NumberFormatException excepcion = assertThrows(
                NumberFormatException.class,
                () -> InputParser.parseInt("Hola")
        );

        assertEquals("No es un entero válido: 'Hola'", excepcion.getMessage());
    }

    @Test
    void parseOperation() {
        org.sergiolozanoprofe.model.OperationType result = InputParser.parseOperation("sum");
        assertEquals(org.sergiolozanoprofe.model.OperationType.ADD, result);
    }
}