package org.sergiolozanoprofe.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.sergiolozanoprofe.model.OperationType;

import static org.junit.jupiter.api.Assertions.*;
class CalculatorServiceTest { private CalculatorService calculator;

    @BeforeEach
    void setUp() {
        calculator = new CalculatorService();
    }

    // TEST DEL METODO add
     // El resultado esperado no es el correcto
    //=====   ESTE TEST FALLA   =====
     /* @Test
    void add_NumerosPositivos() {
        assertEquals(10.0, calculator.add(7, 4),
                "ERROR: la suma no es correcta");
    }
    }
    */
    @Test
    void add_NumerosPositivos() {
        assertEquals(10.0, calculator.add(7, 3));

    }

    @Test
    void add_NumerosNegativos() {
        assertEquals(-4.0, calculator.add(-6, 2));
    }

    @Test
    void add_Numerocero() {
        assertEquals(5.0, calculator.add(5, 0));
    }




    // TEST DEL METODO subtract
    // ===== ESTE TEST FALLA =====
    /* @Test
     void subtract_NumeroPositivoMALO() {
        assertEquals(4.0, calculator.subtract(6, 3));
    }
     */
    @Test
    void subtract_NumeroPositivo() {
        assertEquals(4.0, calculator.subtract(7, 3));
    }

    @Test
    void subtract_NumerosNegativos() {
        assertEquals(-2.0, calculator.subtract(3, 5));
    }




    // TEST DEL METODO multiply
    //este no funciona porque se agrego un numero negativo y tambien porque no devuelve el numero esperado
    // ===== ESTE TEST FALLA =====
    /*
      @Test
    void multiplicarConNumerosNegativosMALO() {
        assertEquals(150, calculator.multiply(4, -3));
    }
*/

    @Test
    void multiplicarConNumerosNegativos() {
        assertEquals(12.0, calculator.multiply(4, 3));
    }

    @Test
    void multiplicarPorElCero() {
        assertEquals(0.0, calculator.multiply(5, 0));
    }

    @Test
    void multiplicar_numeros_negativos() {
        assertEquals(-15.0, calculator.multiply(-5, 3));
    }



    // ========== TEST DEL METODO divide  =============
    // este falla porque el resultado no es el esperado y ta,bien aqui uso de lo capturar el error para poder
    // mostrarlo en la pantalla
     // =====  ESTE TEST FALLA  =====
    /*
    @Test
    double resultado =5;
        try{
            assertEquals(resultado, calculator.divide(10, 3));
        } catch (AssertionError e){
            System.out.println("Error, resultado inesperado");
            }
        }
    */
    @Test
    void divide_normal() {
        assertEquals(5.0, calculator.divide(10, 2));
    }

    @Test
    void divideConResultadoDecimal() {
        assertEquals(2.5, calculator.divide(5, 2));
    }

    @Test
    void divideConCeroUsandoLaExcepcionAritmetica() {
        assertThrows(ArithmeticException.class, () ->
                calculator.divide(10, 0));
    }
}