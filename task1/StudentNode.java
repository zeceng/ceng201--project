public class StudentNode {
    Student data;
    StudentNode next;

    // Node wraps a student and points to the next entry
    StudentNode(Student data) {
        this.data = data;
        this.next = null;
    }
}