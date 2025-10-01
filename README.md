# Student Grading System (Java)

A command-line based Student Grading System built in Java.  
It allows entry of student details, subjects, and marks, then generates a grade sheet.

## Features
- Enter multiple students with roll number and subject details
- Marks validation (0–100 only)
- Automatic grade calculation:
  - F (Fail) if marks < 33 in any subject
  - A (>= 80%)
  - B (70–79%)
  - C (60–69%)
  - D (< 60%)
- Tabular output with marks, percentage, and grade

## How to Run
1. Compile:
   ```bash
   javac Grading.java
