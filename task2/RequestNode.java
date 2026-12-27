public class RequestNode {
    RegistrationRequest data;
    RequestNode next;

    // Node for linked-list based queue
    RequestNode(RegistrationRequest data) {
        this.data = data;
        this.next = null;
    }
}