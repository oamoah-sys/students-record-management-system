package com.oamoah.students.service;

import com.oamoah.students.exception.InvalidInputException;
import com.oamoah.students.model.Course;
import com.oamoah.students.model.CourseResult;
import com.oamoah.students.model.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StudentRepository {
    private final List<Student> students = new ArrayList<>();

    public StudentRepository() {
        seed();
    }

    public List<Student> getStudents() {
        return Collections.unmodifiableList(students);
    }

    public void add(Student student) throws InvalidInputException {
        if (student == null) {
            throw new InvalidInputException("Student is required.");
        }
        if (findById(student.getId()).isPresent()) {
            throw new InvalidInputException("A student with this ID already exists.");
        }
        students.add(student);
    }

    public boolean removeById(String id) {
        return students.removeIf(student -> student.getId().equalsIgnoreCase(id));
    }

    public Optional<Student> findById(String id) {
        if (id == null) {
            return Optional.empty();
        }
        return students.stream()
                .filter(student -> student.getId().equalsIgnoreCase(id.trim()))
                .findFirst();
    }

    public List<Student> search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getStudents();
        }
        String needle = query.trim().toLowerCase();
        return students.stream()
                .filter(student -> student.getId().toLowerCase().contains(needle)
                        || student.getFullName().toLowerCase().contains(needle)
                        || student.getProgramme().toLowerCase().contains(needle)
                        || student.getLevel().toLowerCase().contains(needle))
                .collect(Collectors.toList());
    }

    private void seed() {
        try {
            Student first = new Student("SRMS001", "Ama Ofori", "0240001111", "General Science", "Level 200");
            first.setAttendancePercent(92);
            first.setFeeBalance(0);
            first.addResult(new CourseResult(new Course("MTH201", "Core Mathematics", 3), 82));
            first.addResult(new CourseResult(new Course("ICT201", "Information Technology", 3), 76));
            students.add(first);

            Student second = new Student("SRMS002", "Kwame Mensah", "0240002222", "Business", "Level 100");
            second.setAttendancePercent(68);
            second.setFeeBalance(650);
            second.addResult(new CourseResult(new Course("BUS101", "Business Studies", 3), 58));
            second.addResult(new CourseResult(new Course("ENG101", "Communication Skills", 2), 62));
            students.add(second);
        } catch (InvalidInputException ex) {
            throw new IllegalStateException("Could not seed student records.", ex);
        }
    }
}
