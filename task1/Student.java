public class Student {
    private int studentId;
    private String name;
    private String department;
    private double gpa;
    private int completedCredits;

    // Initialize all student fields at creation
    public Student(int studentId, String name, String department, double gpa, int completedCredits) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.completedCredits = completedCredits;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCompletedCredits() {
        return completedCredits;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void setCompletedCredits(int completedCredits) {
        this.completedCredits = completedCredits;
    }

    @Override
    public String toString() {
        // Keep output compact for console logs
        return String.format("ID: %d | %s | %s | GPA: %.2f | Credits: %d",
                studentId, name, department, gpa, completedCredits);
    }
}