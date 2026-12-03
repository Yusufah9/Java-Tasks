public class reverseLinkedList {

    public static Node reverse(Node head) {
        Node previous = null;
        Node current = head;

        while (current != null) {
            Node next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }

        return previous;
    }

    public static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.value + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Node n1 = new Node(1);
        n1.next = new Node(2);
        n1.next.next = new Node(3);
        n1.next.next.next = new Node(4);

        System.out.print("before: ");
        printList(n1);
        Node reversed1 = reverse(n1);
        System.out.print("after:  ");
        printList(reversed1);

        System.out.print("empty:  ");
        printList(reverse(null));

        Node single = new Node(7);
        System.out.print("single: ");
        printList(reverse(single));
    }
}

