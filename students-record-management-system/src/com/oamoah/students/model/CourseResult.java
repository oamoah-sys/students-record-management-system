package com.oamoah.students.model;

import com.oamoah.students.exception.InvalidInputException;

public class CourseResult {
    private final Course course;
    private final int score;
    private final Grade grade;

    public CourseResult(Course course, int score) throws InvalidInputException {
        if (course == null) {
            throw new InvalidInputException("Course is required.");
        }
        this.course = course;
        this.score = score;
        this.grade = Grade.fromScore(score);
    }

    public Course getCourse() {
        return course;
    }

    public int getScore() {
        return score;
    }

    public Grade getGrade() {
        return grade;
    }

    public double getQualityPoints() {
        return course.getCreditHours() * grade.getPoints();
    }

    public int getCreditHours() {
        return course.getCreditHours();
    }
}
