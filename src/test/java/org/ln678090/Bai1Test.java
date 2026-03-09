package org.ln678090;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Bai1Test {

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void sum1() {
        Bai1 bai1 = new Bai1();
        int[] arr = {1, 2, 3, 4, 5,1000};
        assertEquals(9, bai1.sum(arr));
    } @Test
    void sum2() {
        Bai1 bai1 = new Bai1();
        int[] arr = {0};
        assertEquals(0, bai1.sum(arr));
    } @Test
    void sum3() {
        Bai1 bai1 = new Bai1();
        int[] arr = {1, 2, 3, 9, 5,101};
        assertEquals(119, bai1.sum(arr));
    } @Test
    void sum4() {
        Bai1 bai1 = new Bai1();
        int[] arr = {};
        assertEquals(0, bai1.sum(arr));
    } @Test
    void su5m() {
        Bai1 bai1 = new Bai1();
        int[] arr = {1, 2, 3, 4, 5,145};
        assertEquals(154, bai1.sum(arr));
    }
    void su5mvalidate() {
        Bai1 bai1 = new Bai1();
        int[] arr = {-1, 2, 3, 4, 5,145};
        assertEquals(154, bai1.sum(arr));
    }
}