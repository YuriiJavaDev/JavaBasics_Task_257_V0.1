package com.yurii.pavlenko;

/**
 * Represents an identity card where the student's name is permanent.
 */
public class StudentIdentityCard {
    // The 'final' keyword means this value is set once and for all
    private final String studentName;

    /**
     * Constructor is the only place where 'final' fields can be initialized
     * based on external input.
     */
    public StudentIdentityCard(String initialName) {
        this.studentName = initialName;
    }

    /**
     * Standard getter to read the permanent name.
     */
    public String getStudentName() {
        return studentName;
    }
}