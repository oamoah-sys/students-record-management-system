package com.oamoah.students.service;

import com.oamoah.students.model.Student;

public class StudentAnalyticsService {
    public String riskLevel(Student student) {
        if (student == null) {
            return "Unknown";
        }
        double average = student.getAverageScore();
        double attendance = student.getAttendancePercent();
        double feeBalance = student.getFeeBalance();

        if (average < 45 || attendance < 60 || feeBalance > 2000) {
            return "High Risk";
        }
        if (average < 60 || attendance < 75 || feeBalance > 500) {
            return "Watch List";
        }
        return "Good Standing";
    }

    public String recommendation(Student student) {
        if (student == null) {
            return "Select a student to view recommendation.";
        }
        String risk = riskLevel(student);
        if ("High Risk".equals(risk)) {
            return "Schedule counselling, contact guardian, and review attendance and fees immediately.";
        }
        if ("Watch List".equals(risk)) {
            return "Monitor weekly, provide academic support, and follow up on outstanding fees.";
        }
        return "Maintain current study plan and encourage continued performance.";
    }
}
