package com.oamoah.students.service;

import com.oamoah.students.exception.InvalidInputException;

public class AuthService {
    private static final String USERNAME = "admin";
    private static final String PIN = "1234";

    public boolean login(String username, String pin) throws InvalidInputException {
        if (username == null || username.trim().isEmpty()) {
            throw new InvalidInputException("Username is required.");
        }
        if (pin == null || pin.trim().isEmpty()) {
            throw new InvalidInputException("PIN is required.");
        }
        if (!USERNAME.equalsIgnoreCase(username.trim()) || !PIN.equals(pin.trim())) {
            throw new InvalidInputException("Wrong username or PIN.");
        }
        return true;
    }
}
