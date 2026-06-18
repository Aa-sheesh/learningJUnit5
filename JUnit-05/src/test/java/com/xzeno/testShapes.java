package com.xzeno;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class testShapes {
    private Shapes shape;
    @BeforeAll
    static void beforeAll(){
        System.out.println("Before all tests");
    }
    @AfterAll
    static void afterAll(){
        System.out.println("After all tests");
    }

    @BeforeEach
    public void init(){
        shape=new Shapes();
        System.out.println("Shape created!");
    }

    @Test
    void testSqArea(){
        int res=shape.calculateSqArea(4);
        assertEquals(16, res,()->"Wrong area of square");
    }

    @Test
    void testSqArea1(){
        int res=shape.calculateSqArea(4);
        assertEquals(16, res,()->"Wrong area of square");
    }

    @AfterEach
    void destroy(){
        System.out.println("After test");
    }
}
