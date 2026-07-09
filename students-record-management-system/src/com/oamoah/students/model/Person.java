package com.oamoah.students.model;

import com.oamoah.students.exception.InvalidInputException;

public abstract class Person {
    private final String id;
    private String fullName;
    private String phone;

    protected Person(String id, String fullName, String phone) throws InvalidInputException {
        if (id == null || id.trim().isEmpty()) {
            throw new InvalidInputException("ID cannot be blank.");
        }
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new InvalidInputException("Full name cannot be blank.");
        }
        this.id = id.trim().toUpperCase();
        this.fullName = fullName.trim();
        this.phone = phone == null ? "" : phone.trim();
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) throws InvalidInputException {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new InvalidInputException("Full name cannot be blank.");
        }
        this.fullName = fullName.trim();
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone == null ? "" : phone.trim();
    }

    public abstract String getRole();
}
