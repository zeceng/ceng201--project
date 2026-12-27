public class Task2Main {
    public static void main(String[] args) {
        RegistrationQueue queue = new RegistrationQueue();
        long baseTime = 1700000000L;

        // Add 8 registration requests
        queue.enqueue(new RegistrationRequest(101, "CENG201", baseTime + 1));
        queue.enqueue(new RegistrationRequest(102, "CENG201", baseTime + 2));
        queue.enqueue(new RegistrationRequest(103, "MATH203", baseTime + 3));
        queue.enqueue(new RegistrationRequest(104, "CENG201", baseTime + 4));
        queue.enqueue(new RegistrationRequest(105, "PHY101", baseTime + 5));
        queue.enqueue(new RegistrationRequest(106, "CENG201", baseTime + 6));
        queue.enqueue(new RegistrationRequest(107, "ENG114", baseTime + 7));
        queue.enqueue(new RegistrationRequest(108, "CENG201", baseTime + 8));

        System.out.println("Initial queue size: " + queue.size());

        // Process (dequeue) 3 requests
        for (int i = 1; i <= 3; i++) {
            RegistrationRequest processed = queue.dequeue();
            System.out.println("Processed " + i + ": " + processed);
        }

        // Print remaining queue
        System.out.println("\n--- Remaining Queue (size: " + queue.size() + ") ---");
        queue.printQueue();
    }
}