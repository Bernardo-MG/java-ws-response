package com.bernardomg.framework.ws.response.test.unit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.bernardomg.framework.ws.response.MainClass;

class MainClassTest {

    @Test
    void returnsProjectName() {
        assertEquals("WS response", MainClass.projectName());
    }
}
