public class Task3Main {
    public static void main(String[] args) {
        DropStack stack = new DropStack();
        long baseTime = 1700001000L;

        // Add 5 course-drop records
        stack.push(new DropRecord(101, "MATH203", baseTime + 1));
        stack.push(new DropRecord(102, "CENG201", baseTime + 2));
        stack.push(new DropRecord(103, "PHY101", baseTime + 3));
        stack.push(new DropRecord(104, "ENG114", baseTime + 4));
        stack.push(new DropRecord(105, "CENG201", baseTime + 5));

        System.out.println("Top record (peek): " + stack.peek());

        // Process (pop) 2 records
        for (int i = 1; i <= 2; i++) {
            DropRecord popped = stack.pop();
            System.out.println("Popped " + i + ": " + popped);
        }

        // Print remaining stack
        System.out.println("\n--- Remaining Stack (size: " + stack.getSize() + ") ---");
        stack.printStack();
    }
}