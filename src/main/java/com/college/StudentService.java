package com.college;

public class StudentService {
    public String getStudentName(int rollNo) {
        if (rollNo == 101) return "Arun";
        if (rollNo == 102) return "Priya";
        return "Student Not Found";
    }

    public boolean isEligible(int marks) {
        return marks >= 40;
    }

    public int calculateTotal(int m1, int m2, int m3) {
        return m1 + m2 + m3;
    }
}
