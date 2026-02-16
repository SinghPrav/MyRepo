package Prepration.codepractise.linklist;

public class MiddleLL {
    Node head;
    public static void main(String[] args) {
        // Example linked list: 1 -> 2 -> 3 -> 4 -> 5
/*        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);*/
        MiddleLL list = new MiddleLL();
        for (int i = 0; i < 5; i++) {
            list.head = list.insertNode(list.head, i + 1);
        }
        Node slow = list.head;
        Node fast = list.head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        System.out.println("Middle node value: " + slow.data);
    }
    Node insertNode(Node head, int data) {
        Node newNode = new Node(data);
        if (head == null) {
            return newNode;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        return head;
    }

    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
        }
    }
}
