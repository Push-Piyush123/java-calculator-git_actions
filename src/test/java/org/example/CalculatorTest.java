package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {

    Calculator cal =new Calculator();

    @Test
    void testadd(){
        assertEquals(15.0,cal.add(10,5));
    }

    @Test
    void testsub(){
        assertEquals(5.0,cal.subtract(10,5));
    }

    @Test
    void testmul(){
        assertEquals(50.0,cal.multiply(10,5));
    }

    @Test
    void testdivide(){
        assertEquals(2.0,cal.divide(10,5));

        assertThrows(
                IllegalArgumentException.class,
                () -> cal.divide(10, 0)
        );

    }


}
