package com.bernardomg.framework.ws.response.test.integration;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import com.bernardomg.framework.ws.response.MainClass;

class MainClassIT {

    @Test
    void integrationSuiteIsConfigured() {
        assertNotNull(MainClass.projectName());
    }
}
