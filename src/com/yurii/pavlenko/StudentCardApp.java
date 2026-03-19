package com.yurii.pavlenko;

/**
 * Entry point for issuing and verifying student identity cards.
 */
public class StudentCardApp {

    public static void main(String[] args) {
        // Issue a card for "Simon"
        StudentIdentityCard card = new StudentIdentityCard("Simon");

        // Read the name via the getter
        System.out.println("Student name: " + card.getStudentName());

        /* Attempting to change the name.
         * The following line would cause a Compilation Error for two reasons:
         * 1. The field is private.
         * 2. The field is final.
         */
        // card.studentName = "Bob";
    }
}