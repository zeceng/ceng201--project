public class Main {
    public static void main(String[] args) {
        UniversitySystem system = new UniversitySystem();
        long baseTime = 1700002000L;

        // 1. Add 10 students
        system.addStudent(new Student(201, "Mirza Erdost", "CENG", 3.12, 48));
        system.addStudent(new Student(202, "Hamza Çalışkan", "CENG", 3.85, 78));
        system.addStudent(new Student(203, "Yiğit Sezer", "EE", 2.74, 40));
        system.addStudent(new Student(204, "Nisa Er", "IE", 3.40, 62));
        system.addStudent(new Student(205, "Eylül Karakaya", "CENG", 3.92, 84));
        system.addStudent(new Student(206, "Fatma Köse", "ME", 2.95, 52));
        system.addStudent(new Student(207, "İrem Şahin", "CENG", 3.55, 68));
        system.addStudent(new Student(208, "Merve Şahin", "EE", 3.20, 56));
        system.addStudent(new Student(209, "Anıl Yılmaz", "IE", 3.67, 74));
        system.addStudent(new Student(210, "Buse Demirbaş", "CENG", 2.50, 36));

        // 2. Add 5 registration requests
        system.addRegistrationRequest(new RegistrationRequest(201, "CENG201", baseTime + 1));
        system.addRegistrationRequest(new RegistrationRequest(205, "CENG201", baseTime + 2));
        system.addRegistrationRequest(new RegistrationRequest(203, "MATH203", baseTime + 3));
        system.addRegistrationRequest(new RegistrationRequest(207, "ENG114", baseTime + 4));
        system.addRegistrationRequest(new RegistrationRequest(999, "PHY101", baseTime + 5));

        // 3. Add 2 drop records
        system.addDropRecord(new DropRecord(202, "PHY101", baseTime + 10));
        system.addDropRecord(new DropRecord(206, "MATH203", baseTime + 11));

        // 4. Process 4 registration requests
        System.out.println("--- Processing 4 Requests ---");
        for (int i = 0; i < 4; i++) {
            system.processRegistrationRequest();
        }

        // 5. Print final system state
        System.out.println();
        system.printSystemState();

        // 6. Sort and print students by GPA
        system.printStudentsSortedByGpa();
    }
}