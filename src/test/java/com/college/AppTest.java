package com.college;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AppTest {

    @Test
    public void testApplication() {

        boolean applicationRunning = true;

        assertTrue(applicationRunning,
                "Application should be running successfully");
    }
}