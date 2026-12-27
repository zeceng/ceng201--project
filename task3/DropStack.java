public class DropStack {
    private DropNode top;
    private int size;

    public DropStack() {
        this.top = null;
        this.size = 0;
    }

    // Push a new drop record onto the top of the stack (LIFO)
    public void push(DropRecord record) {
        DropNode newNode = new DropNode(record);
        newNode.next = top;
        top = newNode;
        size++;
    }

    // Remove and return the most recent drop record
    public DropRecord pop() {
        if (top == null) {
            return null;
        }
        DropRecord removed = top.data;
        top = top.next;
        size--;
        return removed;
    }

    // View the top record without removing it
    public DropRecord peek() {
        if (top == null) {
            return null;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int getSize() {
        return size;
    }

    public void printStack() {
        if (top == null) {
            System.out.println("Stack is empty.");
            return;
        }
        DropNode current = top;
        int index = 1;
        while (current != null) {
            System.out.println(index + ". " + current.data);
            current = current.next;
            index++;
        }
    }
}