package com.xzeno;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class reverseStringTest {
    @Test
    public void test(){
        reverseString r=new reverseString();
        String res=r.ReverseString("Aashish");
        String expectedRes="hsihsaA";
        try{
            assertEquals(expectedRes,res);
            System.out.println("Tests Complete");
        }catch (Exception e){
            System.out.println("Error"+e);
        }
    }

}
