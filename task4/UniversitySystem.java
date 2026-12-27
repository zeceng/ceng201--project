public class UniversitySystem {
    private StudentList studentList;
    private RegistrationQueue registrationQueue;
    private DropStack dropStack;

    public UniversitySystem() {
        this.studentList = new StudentList();
        this.registrationQueue = new RegistrationQueue();
        this.dropStack = new DropStack();
    }

    // Add a registered student to the linked list
    public void addStudent(Student student) {
        studentList.addStudent(student);
    }

    // Add a course registration request to the FIFO queue
    public void addRegistrationRequest(RegistrationRequest request) {
        registrationQueue.enqueue(request);
    }

    // Add a course-drop record to the LIFO stack
    public void addDropRecord(DropRecord record) {
        dropStack.push(record);
    }

    // Process the next waiting registration request
    public void processRegistrationRequest() {
        RegistrationRequest req = registrationQueue.dequeue();
        if (req == null) {
            System.out.println("No pending registration requests.");
            return;
        }

        Student student = studentList.findStudent(req.getStudentId());
        if (student != null) {
            System.out.println("Processed request -> " + req + " | Student: " + student.getName());
        } else {
            System.out.println("Processed request -> " + req + " | Warning: student ID not found in list.");
        }
    }

    public void printSystemState() {
        System.out.println("=== SYSTEM STATE ===");
        System.out.println("\n[Registered Students - Linked List]");
        studentList.printList();

        System.out.println("\n[Waiting Requests - Queue]");
        registrationQueue.printQueue();

        System.out.println("\n[Drop Records - Stack]");
        dropStack.printStack();
    }

    // Insertion Sort by GPA (descending) using a copy so the linked list order stays intact
    public void printStudentsSortedByGpa() {
        int n = studentList.getSize();
        if (n == 0) {
            System.out.println("No students to sort.");
            return;
        }

        Student[] arr = new Student[n];
        StudentNode current = studentList.getHead();
        int idx = 0;
        while (current != null) {
            arr[idx++] = current.data;
            current = current.next;
        }

        // Insertion sort from highest GPA to lowest
        for (int i = 1; i < n; i++) {
            Student key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].getGpa() < key.getGpa()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }

        System.out.println("\n=== STUDENTS SORTED BY GPA (DESC) ===");
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + ". " + arr[i]);
        }
    }
}
