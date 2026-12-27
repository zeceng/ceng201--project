public class DropNode {
    DropRecord data;
    DropNode next;

    // Node for linked-list based stack
    DropNode(DropRecord data) {
        this.data = data;
        this.next = null;
    }
}