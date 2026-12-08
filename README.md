# Student Management System

A small Java assignment about student records. The program creates five students, puts them in a course, and prints a few results.

## Project overview

There are three classes. `Student` stores one student's details. `Course` keeps an array of students and works out the course average and the student with the most credits. `Main` creates the sample data and prints the results.

The fields in `Student` are private. GPA is checked to stay between 0.0 and 4.0, and credits cannot be negative. The program also checks for blank names and invalid course positions.

## Class descriptions

### Student

`Student` stores `name`, `id`, `major`, `gpa`, and `credits`. The constructor gets the first three values; GPA and credits begin at 0. Getters and setters are used to access the fields. `updateGPA` checks the GPA, `addCredits` adds credits, and `isHonors` is true when GPA is at least 3.5. `toString` prints the student on one line.

### Course

`Course` has a name, an instructor, and a fixed-size `Student[]`. `addStudent` puts a student in a chosen slot. `courseAverageGPA` averages the students in the array, and `highestCreditStudent` finds the one with the most credits. Both skip empty slots. For an empty course, the average is 0.0 and there is no highest-credit student.

### Main

`Main` fills the array with five students, sets their GPAs and credits, and adds them to a course. It then prints the records and results. The three array methods are `getTopStudent`, `countHonors`, and `totalCredits`.

## Compile and run

From the repository folder, compile and run the program with:

```powershell
javac -d out src/Student.java src/Course.java src/Main.java
java -cp out Main
```

Or open a terminal in `src/` and run `javac *.java`, then `java Main`.

## Example output

Names and values below are the sample data currently in `Main.java`:

```text
STUDENTS
Maya Chen (ID: S1001) - Computer Science | GPA: 3.82 | Credits: 42 | Honors: Yes
Omar Ali (ID: S1002) - Mathematics | GPA: 3.40 | Credits: 51 | Honors: No
Lena Park (ID: S1003) - Biology | GPA: 3.67 | Credits: 36 | Honors: Yes
Noah Reed (ID: S1004) - Computer Science | GPA: 2.95 | Credits: 60 | Honors: No
Ava Patel (ID: S1005) - Physics | GPA: 3.91 | Credits: 45 | Honors: Yes

COURSE
Introduction to Programming, taught by Dr. Rivera (5/5 students)
Average GPA: 3.55
Most credits: Noah Reed (60)

ARRAY SUMMARY
Highest GPA: Ava Patel (3.91)
Honors students: 3
Total credits: 234
```

## Results and analysis

The five GPAs add up to 17.75. Dividing that by five gives the average, 3.55. Noah Reed has the most credits, 60, and Ava Patel has the highest GPA, 3.91. Maya, Lena, and Ava have GPAs of at least 3.5, so there are three honors students. The credits add up to 234. These totals match the program output.

The sample fills all five course slots. The calculation methods also skip empty slots, so they can handle an array that is not full.

## Screenshot

![Program output](docs/screenshots/photo_2026-12-09_03-06-37.jpg)

## Reflection

This example shows how the classes split up the work. `Student` stores and checks one record, `Course` calculates results from the student array, and `Main` prints them. Keeping the GPA and credit checks in `Student` puts those rules in one place. The loops also skip empty array positions, which matters if fewer than five students are enrolled.

## Repository layout

```text
assignment1-Sailaubek-Yerkhat-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   └── screenshots/
├── README.md
└── .gitignore
```

## Git workflow

The commit history shows the project being added in steps: the folder structure, the student and course classes, the driver, then the README and screenshot.

Submit this repository's URL in Moodle.
