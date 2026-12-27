public class Task1Main {
    public static void main(String[] args) {
        StudentList list = new StudentList();

        // Add 5 students
        list.addStudent(new Student(101, "Poyraz Aslan", "CENG", 3.15, 60));
        list.addStudent(new Student(102, "Alp Demir", "CENG", 2.90, 45));
        list.addStudent(new Student(103, "Mine Çakıl", "EE", 3.80, 72));
        list.addStudent(new Student(104, "Mert Kaya", "IE", 2.10, 50));
        list.addStudent(new Student(105, "Elif Güney", "CENG", 3.65, 66));

        // Remove one student by ID
        boolean removed = list.removeStudent(102);
        System.out.println("Removed ID 102: " + removed);

        // Search for one student by ID
        Student found = list.findStudent(103);
        System.out.println("Search ID 103: " + (found != null ? found : "Not found"));

        // Print final list
        System.out.println("\n--- Final Student List ---");
        list.printList();
    }
}