package com.xzeno;

import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTimeout;

public class testSortingRecursive {
    @Test
    void testingSortingMethod_Performance(){
        sortingRecursive sr=new sortingRecursive();
        int[] unsorted={2,5,1};
        assertTimeout(Duration.ofMillis(10),()->sr.sort(unsorted));
    }
}
