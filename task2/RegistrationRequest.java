public class RegistrationRequest {
    private int studentId;
    private String courseCode;
    private long requestTime;

    // Store a single course registration request
    public RegistrationRequest(int studentId, String courseCode, long requestTime) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.requestTime = requestTime;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public long getRequestTime() {
        return requestTime;
    }

    @Override
    public String toString() {
        return String.format("StudentID: %d | Course: %s | Time: %d",
                studentId, courseCode, requestTime);
    }
}