package com.oamoah.students;

import com.oamoah.students.model.Student;
import com.oamoah.students.service.StudentAnalyticsService;
import com.oamoah.students.service.StudentRepository;

public class TestHarness {
    public static void main(String[] args) {
        StudentRepository repository = new StudentRepository();
        Student student = repository.getStudents().get(0);
        StudentAnalyticsService analyticsService = new StudentAnalyticsService();

        System.out.println("Student: " + student.getFullName());
        System.out.printf("Average Score: %.1f%n", student.getAverageScore());
        System.out.printf("GPA: %.2f%n", student.getGpa());
        System.out.println("Risk Level: " + analyticsService.riskLevel(student));
        System.out.println("Recommendation: " + analyticsService.recommendation(student));
    }
}
