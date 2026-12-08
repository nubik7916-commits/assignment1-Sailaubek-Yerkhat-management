# Student Management System

Assignment 1 for practicing Java classes, arrays, and object-oriented programming.

## Project overview

This command-line program stores student records and demonstrates a few ways to work with them. The `Student` class holds a student's name, ID, major, GPA, and earned credits. The `Course` class keeps an array of enrolled students and calculates the average GPA and the student with the most credits. The `Main` class creates five students, updates their records, and prints course and class-wide summaries.

The project uses private fields, constructors, getters and setters, loops, conditionals, and arrays of objects. Basic checks reject blank text, GPAs outside 0.0–4.0, negative credits, and course indexes outside the array.

## Class descriptions

### Student

The constructor takes a name, ID, and major. Its private fields are `name`, `id`, `major`, `gpa`, and `credits`; GPA and credits start at 0.0 and 0. Getters and setters are provided for all five fields. `addCredits` increases earned credits, `updateGPA` changes the GPA, `isHonors` returns true for a GPA of at least 3.5, and `toString` prints a readable record.

### Course

A course has a name, instructor, and fixed-capacity `Student[]`. It stores student references in the array, demonstrating a has-a relationship. `addStudent` places a student in a selected position, `courseAverageGPA` averages occupied positions, and `highestCreditStudent` returns the enrolled student with the most credits. Empty positions are skipped. An empty course has an average of 0.0 and no highest-credit student.

### Main

The driver creates five students, updates their GPAs and credits, adds them to a course, and prints the results. The static methods `getTopStudent`, `countHonors`, and `totalCredits` process the full student array. Empty entries are skipped.

## Compile and run

Install a Java Development Kit and use the repository-root commands below. Alternatively, open a terminal in `src/` and run `javac *.java` followed by `java Main`.

```powershell
javac -d out src/Student.java src/Course.java src/Main.java
java -cp out Main
```

## Example output

The program was compiled and run with the sample records in `Main`. It produced:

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

The five GPAs add up to 17.75, so the course average is 17.75 divided by 5, or 3.55. Noah Reed has the most earned credits, with 60. Ava Patel has the highest GPA at 3.91. Maya Chen, Lena Park, and Ava Patel meet the honors cutoff of 3.5, giving three honors students. The five credit totals add up to 234.

These results show that the course calculation finds an average and a credit leader, while the array methods find the top GPA, count honors students, and add earned credits. The current sample fills all five course positions; the methods also skip empty array positions when they occur.

## Screenshot

The screenshot below shows the program compiled and run in the Windows command prompt. It includes the compile and launch commands and complete output. ![Program output](docs/screenshots/photo_2026-12-09_03-06-37.jpg)





## Reflection

Working on this program helped me understand how the two classes work together. I kept a student's details private and used methods such as `updateGPA` and `addCredits` to change them. The course then uses the student objects to calculate the average GPA and find who has earned the most credits. This helped me see why it is useful to give each class a clear responsibility.

One part I had to think about was the unused spaces in the course array. I made the calculations skip those spaces so they only include enrolled students. I also added checks for invalid GPAs, negative credits, and incorrect indexes. These cases made me pay more attention to how the program should handle incomplete or invalid data. Keeping the fields private and validating changes inside `Student` means GPA and credit rules are checked in one place. This is encapsulation: the class protects its state and exposes controlled methods for updates.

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

The list below highlights five representative milestones from the repository's development history:

1. `init: add project structure`
2. `feat(student): implement student records`
3. `feat(course): add course enrollment and calculations`
4. `feat(driver): process student array`
5. `docs(readme): add project report and run steps`

The GitHub repository is the official project copy. Submit its repository URL in Moodle.
