package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void testAdd() {
        int result = App.add(5, 3);
        assertEquals(8, result);
    }
}
