import java.util.Locale;

/** Stores the basic academic information for one student. */
public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = requireText(name, "Name"); }

    public String getId() { return id; }
    public void setId(String id) { this.id = requireText(id, "ID"); }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = requireText(major, "Major"); }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { updateGPA(gpa); }

    public int getCredits() { return credits; }
    public void setCredits(int credits) {
        if (credits < 0) throw new IllegalArgumentException("Credits cannot be negative.");
        this.credits = credits;
    }

    public void addCredits(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Credits to add cannot be negative.");
        credits += amount;
    }

    public void updateGPA(double newGPA) {
        if (Double.isNaN(newGPA) || newGPA < 0.0 || newGPA > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0.");
        }
        gpa = newGPA;
    }

    public boolean isHonors() { return gpa >= 3.5; }

    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be blank.");
        }
        return value.trim();
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s (ID: %s) - %s | GPA: %.2f | Credits: %d | Honors: %s",
                name, id, major, gpa, credits, isHonors() ? "Yes" : "No");
    }
}
