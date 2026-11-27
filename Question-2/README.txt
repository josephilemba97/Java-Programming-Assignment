# STUDENT RECORDS MANAGER
## Question 2 – Programming in Java

### Author Details
Name: Joseph Ilemba

Registration Number: 25311351028

### Description
This is a Java Swing application for managing student records. It allows users to add, save, load, display, search and undo student records.

### Features
1. Add student records using name, course and mark.
2. Generate unique student IDs using Random.
3. Record the date and time each student is added.
4. Store records in a Vector.
5. Display records using Enumeration.
6. Undo the most recently added record using Stack.
7. Save records to students.txt using FileWriter.
8. Create a backup file called students.bak using FileOutputStream.
9. Load records using FileReader and StringTokenizer.
10. Search for students by name using Scanner.
11. Handle invalid marks and file input/output errors.

### Project Files
- Student.java – Stores student information.
- StudentManager.java – Main graphical application.
- ConsoleSearch.java – Searches for students by name.
- students.txt – Stores student records.
- students.bak – Backup of student records.

### Requirements
Java Development Kit (JDK) 8 or later.

### How to Compile
Open PowerShell in the Question-2 folder and run:

`javac *.java`

### How to Run
Run the following command:

`java StudentManager`