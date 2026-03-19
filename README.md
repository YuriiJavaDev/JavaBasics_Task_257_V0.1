# Student Identity Card: Data Immutability (JavaBasics_Task_257_V0.1)

## 📖 Description
In security-sensitive systems, certain information must remain constant throughout the object's lifecycle. This project demonstrates **Immutability** using the `final` keyword in Java. By declaring the `studentName` field as `final`, we ensure that once the value is assigned in the constructor, it cannot be modified by any other part of the program. This pattern provides a high level of thread safety and data integrity.

## 📋 Requirements Compliance
- **Final Modifier**: Applied `final` to the `studentName` field to prevent reassignment.
- **Constructor Initialization**: Established the only point of data entry during object creation.
- **Safe Exposure**: Provided a public getter for reading the data while keeping the field private.
- **Error Prevention**: Demonstrated that any attempt to change the name results in a compilation error.

## 🚀 Architectural Stack
- Java 8+ (Keywords: final, Immuntable Objects)

## 🏗️ Implementation Details
- **StudentIdentityCard**: The Immutable Model. Holds the student's permanent name.
- **StudentCardApp**: The Application Entry Point. Creates and verifies the identity card.

## 📋 Expected result
```text
Student name: Simon
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_257/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                  ├── StudentIdentityCard.java
    │                  └── StudentCardApp.java
    └── README.md

Code
```java
package com.yurii.pavlenko;

public class StudentCardApp {

    public static void main(String[] args) {

        StudentIdentityCard card = new StudentIdentityCard("Simon");

        System.out.println("Student name: " + card.getStudentName());

        /* Attempting to change the name.
         * The following line would cause a Compilation Error for two reasons:
         * 1. The field is private.
         * 2. The field is final.
         */
        // card.studentName = "Bob";
    }
}
```
```java
package com.yurii.pavlenko;

public class StudentIdentityCard {

    private final String studentName;

    public StudentIdentityCard(String initialName) {
        this.studentName = initialName;
    }

    public String getStudentName() {
        return studentName;
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
