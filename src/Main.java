import java.util.Locale;

/** Runs a small student and course example from the command line. */
public class Main {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Maya Chen", "S1001", "Computer Science"),
            new Student("Omar Ali", "S1002", "Mathematics"),
            new Student("Lena Park", "S1003", "Biology"),
            new Student("Noah Reed", "S1004", "Computer Science"),
            new Student("Ava Patel", "S1005", "Physics")
        };

        students[0].updateGPA(3.82);
        students[0].addCredits(42);
        students[1].updateGPA(3.40);
        students[1].addCredits(51);
        students[2].updateGPA(3.67);
        students[2].addCredits(36);
        students[3].updateGPA(2.95);
        students[3].addCredits(60);
        students[4].updateGPA(3.91);
        students[4].addCredits(45);

        System.out.println("STUDENTS");
        for (Student student : students) System.out.println(student);

        Course course = new Course("Introduction to Programming", "Dr. Rivera", students.length);
        for (int i = 0; i < students.length; i++) course.addStudent(students[i], i);

        Student courseLeader = course.highestCreditStudent();
        System.out.println("\nCOURSE");
        System.out.println(course);
        System.out.printf(Locale.US, "Average GPA: %.2f%n", course.courseAverageGPA());
        System.out.println("Most credits: " + courseLeader.getName() + " (" + courseLeader.getCredits() + ")");

        Student top = getTopStudent(students);
        System.out.println("\nARRAY SUMMARY");
        System.out.println("Highest GPA: " + top.getName() + " ("
                + String.format(Locale.US, "%.2f", top.getGpa()) + ")");
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        requireStudents(arr);
        Student top = null;
        for (Student student : arr) {
            if (student != null && (top == null || student.getGpa() > top.getGpa())) top = student;
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        requireStudents(arr);
        int count = 0;
        for (Student student : arr) if (student != null && student.isHonors()) count++;
        return count;
    }

    public static int totalCredits(Student[] arr) {
        requireStudents(arr);
        int total = 0;
        for (Student student : arr) if (student != null) total += student.getCredits();
        return total;
    }

    private static void requireStudents(Student[] arr) {
        if (arr == null) throw new IllegalArgumentException("Student array cannot be null.");
    }
}
