public class RegistrationQueue {
    private RequestNode front;
    private RequestNode rear;
    private int count;

    public RegistrationQueue() {
        this.front = null;
        this.rear = null;
        this.count = 0;
    }

    // Add request to the back of the queue (FIFO)
    public void enqueue(RegistrationRequest request) {
        RequestNode newNode = new RequestNode(request);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    // Remove and return the oldest request at the front
    public RegistrationRequest dequeue() {
        if (front == null) {
            return null;
        }
        RegistrationRequest removed = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        count--;
        return removed;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public void printQueue() {
        if (front == null) {
            System.out.println("Queue is empty.");
            return;
        }
        RequestNode current = front;
        int index = 1;
        while (current != null) {
            System.out.println(index + ". " + current.data);
            current = current.next;
            index++;
        }
    }
}