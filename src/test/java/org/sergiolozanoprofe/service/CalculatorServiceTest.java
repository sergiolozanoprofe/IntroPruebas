package org.sergiolozanoprofe.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {
    CalculatorService calc = new CalculatorService();


    @Test
    void addBien() {
        assertEquals(4, calc.add(2,2));
    }
    @Test
    void addMal() {
        assertEquals(4, calc.add(2,1));
    }

    @Test
    void subtractBien() {
        assertEquals(5, calc.subtract(8,3));
    }
    @Test
    void subtractMal() {
        assertEquals(5, calc.subtract(8,6));
    }
    @Test
    void subtractConNegativo() {//resta
        assertEquals(13, calc.subtract(8,-5));
    }
    @Test
    void subtractConChar() {
        assertEquals(-89, calc.subtract(8,'a'));
    }


    @Test
    void multiplyconChar() {
        assertEquals(776, calc.multiply(8,'a'));
    }

    @Test
    void multiplyBien() {
        assertEquals(20, calc.multiply(5,4));
    }

    @Test
    void multiplyMal() {
        assertEquals(20, calc.multiply(5,8));
    }


    @Test
    void divideBien() {
        double total=2;
        try{
            assertEquals(total, calc.divide(4,2));

        }catch(Exception e){
            System.out.println("ERROR");

        }
    }
    @Test
    void divideMal() {
        double total=2;
        try{
            assertEquals(total, calc.divide(4,0));
            fail("Ha introducido un 0");

        }catch(Exception e){
            System.out.println("ERROR");

        }
    }
}