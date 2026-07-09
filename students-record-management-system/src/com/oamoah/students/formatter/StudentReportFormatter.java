package com.oamoah.students.formatter;

import com.oamoah.students.model.CourseResult;
import com.oamoah.students.model.Student;
import com.oamoah.students.service.StudentAnalyticsService;

public class StudentReportFormatter {
    private final StudentAnalyticsService analyticsService = new StudentAnalyticsService();

    public String format(Student student) {
        if (student == null) {
            return "No student selected.";
        }
        StringBuilder builder = new StringBuilder();
        builder.append("SMART STUDENT RECORD REPORT\n\n");
        builder.append("Student ID : ").append(student.getId()).append("\n");
        builder.append("Name       : ").append(student.getFullName()).append("\n");
        builder.append("Phone      : ").append(student.getPhone()).append("\n");
        builder.append("Programme  : ").append(student.getProgramme()).append("\n");
        builder.append("Level      : ").append(student.getLevel()).append("\n");
        builder.append(String.format("Attendance : %.1f%%%n", student.getAttendancePercent()));
        builder.append(String.format("Fee Balance: GHS %.2f%n", student.getFeeBalance()));
        builder.append(String.format("GPA        : %.2f%n", student.getGpa()));
        builder.append(String.format("Average    : %.1f%n", student.getAverageScore()));
        builder.append("Risk Level : ").append(analyticsService.riskLevel(student)).append("\n");
        builder.append("Advice     : ").append(analyticsService.recommendation(student)).append("\n\n");
        builder.append(String.format("%-10s %-28s %7s %7s %7s%n", "Code", "Course", "Credit", "Score", "Grade"));
        builder.append("--------------------------------------------------------------\n");
        for (CourseResult result : student.getResults()) {
            builder.append(String.format(
                    "%-10s %-28s %7d %7d %7s%n",
                    result.getCourse().getCode(),
                    shorten(result.getCourse().getTitle(), 28),
                    result.getCreditHours(),
                    result.getScore(),
                    result.getGrade().getLabel()));
        }
        return builder.toString();
    }

    private String shorten(String text, int limit) {
        if (text.length() <= limit) {
            return text;
        }
        return text.substring(0, limit - 3) + "...";
    }
}
