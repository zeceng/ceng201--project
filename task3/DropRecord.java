public class DropRecord {
    private int studentId;
    private String courseCode;
    private long dropTime;

    // Store a single course-drop event
    public DropRecord(int studentId, String courseCode, long dropTime) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.dropTime = dropTime;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public long getDropTime() {
        return dropTime;
    }

    @Override
    public String toString() {
        return String.format("StudentID: %d | Course: %s | DropTime: %d",
                studentId, courseCode, dropTime);
    }
}