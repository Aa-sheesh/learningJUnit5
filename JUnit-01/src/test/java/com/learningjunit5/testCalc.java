package com.learningjunit5;

import org.junit.Test;

import static org.junit.Assert.*;

public class testCalc {
    @Test
    public void test(){
        Calc c=new Calc();
        int res=c.add(1,100);
        int expectedRes=101;

        assertEquals(res,expectedRes);
    }
}
