package com.xzeno;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
//import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class ShapesTest {
    @Test
    void testShapes() {
        Shapes s = new Shapes();
        double res1 = s.calculateSquareArea(4);
        double res2 = s.calculateCircleArea(4);
        assertEquals(res1, 16, "Area of square is wrong");
//        assertNotEquals(res1,16,"Area of square is correct");
        assertEquals(res2, 48, () -> "Area of circle");
        //Supplier Function- only if test case fails then evaluated but for string, it is evaluated in both cases but shown only if test case fails



    }

    @Test
    void testTrue(){
        assertTrue(true,"Failed because not true");
    }
    @Test
    void testArray(){
        int []array={1,2,3,4,5};
        int []expectedarray={1,2,3,4,5};

        assertArrayEquals(expectedarray,array,"Not same arrays");
    }
}
