package com.college;

public class App {
    public static void main(String[] args) {
        StudentService service = new StudentService();
        System.out.println("Student Management System");
        System.out.println("Student 101: " + service.getStudentName(101));
        System.out.println("Eligible (45 marks): " + service.isEligible(45));
        System.out.println("Total: " + service.calculateTotal(70, 80, 90));
    }
}
