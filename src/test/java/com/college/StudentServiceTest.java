package com.college;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {
    private final StudentService service = new StudentService();

    @Test
    void testStudentName() {
        assertEquals("Arun", service.getStudentName(101));
    }

    @Test
    void testInvalidStudent() {
        assertEquals("Student Not Found", service.getStudentName(999));
    }

    @Test
    void testEligibleStudent() {
        assertTrue(service.isEligible(75));
    }

    @Test
    void testNotEligibleStudent() {
        assertFalse(service.isEligible(35));
    }

    @Test
    void testPassingBoundary() {
        assertTrue(service.isEligible(40));
    }

    @Test
    void testTotalMarks() {
        assertEquals(240, service.calculateTotal(70, 80, 90));
    }
}
