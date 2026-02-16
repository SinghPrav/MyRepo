package Prepration.codepractise.linklist;
// Given the head of a singly linked list, group all the nodes with odd indices together
// followed by the nodes with even indices, and return the reordered list.
// Note that the first node is considered odd, and the second node is even, and so on.
public class OddEvenLL {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
        }
    }
    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        head = oddEvenList(head);
        printList(head);
    }

    private static Node oddEvenList(Node head) {
            // Handle edge cases
            if (head == null || head.next == null) {
                return head;
            }

            Node odd = head;
            Node even = head.next;
            Node evenHead = even;

            while (even != null && even.next != null) {
                odd.next = even.next;
                odd = odd.next;
                even.next = odd.next;
                even = even.next;
            }

            odd.next = evenHead;
            return head;
        }

    private static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + "->");
            current = current.next;
        }
    }
}
