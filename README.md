# Student Management System

A console-based Student Management System written in Java. It lets you add, view, search, update, and delete student records, and saves everything to a CSV file so your data is still there the next time you run it.

## Features

- Add students with an auto-generated unique ID
- View all students in a formatted table
- Search students by name or course (partial and case-insensitive)
- Update a student's details (leave a field blank to keep its current value)
- Delete a student by ID
- Automatic saving to `students.csv` after every change
- Input validation for empty fields and invalid numbers

## Requirements

- Java Development Kit (JDK) 11 or newer

## How to Run

From the `src` folder:

```
javac StudentManagement/StudManagement.java
java StudentManagement.StudManagement
```

Or open the project in Eclipse or IntelliJ IDEA and run `StudManagement.java`.

## Menu

```
===== STUDENT MANAGEMENT SYSTEM =====
1. Add student
2. View all students
3. Search student
4. Update student
5. Delete student
6. Save and exit
```



## Project Structure

```
student-management/
├── src/
│   └── StudentManagement/
│       └── StudManagement.java
├── students.csv        (created automatically)
├── .gitignore
└── README.md
```

## Concepts Used

- Object-oriented programming (a `Student` class with encapsulation)
- Collections (`ArrayList`)
- File handling (reading and writing CSV with `BufferedReader` and `PrintWriter`)
- Exception handling (`try/catch`, `NumberFormatException`, `IOException`)
- Input validation helper methods

## Notes

- Commas typed into any field are replaced with spaces, so they don't break the CSV format.
- Student IDs continue from the highest ID in the file, so IDs are never reused after a restart.

## Future Improvements

- Add grades and a GPA calculator
- Sort students by name, age, or course
- Store data in a MySQL database using JDBC
- Add a graphical interface with JavaFX or Swing

## Author

Ngeru John
