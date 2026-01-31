package org.sergiolozanoprofe.util;

import org.junit.jupiter.api.Test;
import org.sergiolozanoprofe.model.OperationType;

import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    @Test
    void parseIntPositivo() {

        try{
            assertEquals(2,InputParser.parseInt("2"));
        } catch (NumberFormatException e) {
            System.out.println("ERROR");
        }
    }
    @Test
    void parseIntNegativo() {

        try{
            assertEquals(2,InputParser.parseInt("-2"));
            fail("Ha introduido un numero negativo");
        } catch (NumberFormatException e) {
            System.out.println("ERROR");
        }
    }
    @Test
    void parseIntLetra() {
        try{
            assertEquals(2,InputParser.parseInt("a"));
            fail("Ha introduido una letra");
        } catch (NumberFormatException e) {
            System.out.println("ERROR");
        }
    }

    @Test
    void parseOperationSuma() {
        assertEquals(OperationType.ADD, InputParser.parseOperation("suma"));
    }
    @Test
    void parseOperationResta() {
        assertEquals(OperationType.ADD, InputParser.parseOperation("subtract"));
    }
    @Test
    void parseOperationDivision() {
        assertEquals(OperationType.ADD, InputParser.parseOperation("/"));
    }
    @Test
    void parseOperationMultiplicacion() {
        assertEquals(OperationType.ADD, InputParser.parseOperation("x"));
    }


    @Test
    void parseOperationMal() {
        try {
            assertEquals(OperationType.ADD, InputParser.parseOperation("2"));

        }catch (IllegalAccessError e){
            System.out.println("ERROR");
        }
    }
}