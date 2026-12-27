public class StudentList {
    private StudentNode head;
    private int size;

    public StudentList() {
        this.head = null;
        this.size = 0;
    }

    // Append a new student at the end of the singly linked list
    public void addStudent(Student s) {
        StudentNode newNode = new StudentNode(s);
        if (head == null) {
            head = newNode;
        } else {
            StudentNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    // Remove the first matching student by id; returns true if deleted
    public boolean removeStudent(int id) {
        if (head == null) {
            return false;
        }

        if (head.data.getStudentId() == id) {
            head = head.next;
            size--;
            return true;
        }

        StudentNode prev = head;
        StudentNode current = head.next;
        while (current != null) {
            if (current.data.getStudentId() == id) {
                prev.next = current.next;
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    // Linear scan by id; returns null when not present
    public Student findStudent(int id) {
        StudentNode current = head;
        while (current != null) {
            if (current.data.getStudentId() == id) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public void printList() {
        if (head == null) {
            System.out.println("No registered students.");
            return;
        }
        StudentNode current = head;
        int index = 1;
        while (current != null) {
            System.out.println(index + ". " + current.data);
            current = current.next;
            index++;
        }
    }

    public int getSize() {
        return size;
    }

    public StudentNode getHead() {
        return head;
    }
}