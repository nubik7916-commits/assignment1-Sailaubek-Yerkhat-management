/** A course keeps a fixed-size array of its enrolled students. */
public class Course {
    private final String courseName;
    private final String instructor;
    private final Student[] students;

    public Course(String courseName, String instructor, int capacity) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be blank.");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor cannot be blank.");
        }
        if (capacity < 1) throw new IllegalArgumentException("Capacity must be at least 1.");
        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        this.students = new Student[capacity];
    }

    public void addStudent(Student student, int index) {
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Student slot is outside the course capacity.");
        }
        if (student == null) throw new IllegalArgumentException("Student cannot be null.");
        students[index] = student;
    }

    public double courseAverageGPA() {
        double total = 0.0;
        int count = 0;
        for (Student student : students) {
            if (student != null) {
                total += student.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : total / count;
    }

    public Student highestCreditStudent() {
        Student highest = null;
        for (Student student : students) {
            if (student != null && (highest == null || student.getCredits() > highest.getCredits())) {
                highest = student;
            }
        }
        return highest;
    }

    @Override
    public String toString() {
        int count = 0;
        for (Student student : students) if (student != null) count++;
        return String.format("%s, taught by %s (%d/%d students)",
                courseName, instructor, count, students.length);
    }
}
