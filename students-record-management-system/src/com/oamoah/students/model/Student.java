package com.oamoah.students.model;

import com.oamoah.students.exception.InvalidInputException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student extends Person {
    private String programme;
    private String level;
    private double attendancePercent;
    private double feeBalance;
    private final List<CourseResult> results = new ArrayList<>();

    public Student(String id, String fullName, String phone, String programme, String level)
            throws InvalidInputException {
        super(id, fullName, phone);
        setProgramme(programme);
        setLevel(level);
        this.attendancePercent = 100.0;
        this.feeBalance = 0.0;
    }

    @Override
    public String getRole() {
        return "Student";
    }

    public String getProgramme() {
        return programme;
    }

    public void setProgramme(String programme) throws InvalidInputException {
        if (programme == null || programme.trim().isEmpty()) {
            throw new InvalidInputException("Programme cannot be blank.");
        }
        this.programme = programme.trim();
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) throws InvalidInputException {
        if (level == null || level.trim().isEmpty()) {
            throw new InvalidInputException("Level cannot be blank.");
        }
        this.level = level.trim();
    }

    public double getAttendancePercent() {
        return attendancePercent;
    }

    public void setAttendancePercent(double attendancePercent) throws InvalidInputException {
        if (attendancePercent < 0 || attendancePercent > 100) {
            throw new InvalidInputException("Attendance must be between 0 and 100.");
        }
        this.attendancePercent = attendancePercent;
    }

    public double getFeeBalance() {
        return feeBalance;
    }

    public void setFeeBalance(double feeBalance) throws InvalidInputException {
        if (feeBalance < 0) {
            throw new InvalidInputException("Fee balance cannot be negative.");
        }
        this.feeBalance = feeBalance;
    }

    public void addResult(CourseResult result) throws InvalidInputException {
        if (result == null) {
            throw new InvalidInputException("Course result is required.");
        }
        results.add(result);
    }

    public List<CourseResult> getResults() {
        return Collections.unmodifiableList(results);
    }

    public int getTotalCredits() {
        int total = 0;
        for (CourseResult result : results) {
            total += result.getCreditHours();
        }
        return total;
    }

    public double getGpa() {
        int credits = getTotalCredits();
        if (credits == 0) {
            return 0.0;
        }
        double quality = 0.0;
        for (CourseResult result : results) {
            quality += result.getQualityPoints();
        }
        return quality / credits;
    }

    public double getAverageScore() {
        if (results.isEmpty()) {
            return 0.0;
        }
        int total = 0;
        for (CourseResult result : results) {
            total += result.getScore();
        }
        return total / (double) results.size();
    }

    @Override
    public String toString() {
        return getId() + " - " + getFullName();
    }
}
