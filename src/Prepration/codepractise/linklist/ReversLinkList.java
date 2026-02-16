package Prepration.codepractise.linklist;

public class ReversLinkList {
    public static void main(String[] args) {
        int arr1[] = {1, 2, 3, 4};

        int size1 = 4;


        // Create first list as 5->6->7
        int i;
        for (i = size1 - 1; i >= 0; --i)
            push(arr1[i]);

        printList();
        System.out.println("Reversed Iterative linked list:");
        reverseList();
        printList();
        System.out.println("Reversed Recursion linked list:");
        head = reverseLinkListByRecursion(head);
        printList();
    }

    static Node head;

    static class Node {
        int data;
        Node next;

        Node(int d) {
            data = d;
            next = null;
        }
    }

    static void push(int item) {
        if (head == null) {
            head = new Node(item);
            return;
        }
        Node node = new Node(item);
        node.next = head;
        head = node;
    }

    static void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
    }

    static Node reverseList() {
            Node prev = null;
            Node current = head;

            while (current != null) {
                Node front = current.next;
                current.next = prev;
                prev = current;
                current = front;
            }

            head = prev;
            return head;
        }

    static Node reverseLinkListByRecursion(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node newHead = reverseLinkListByRecursion(head.next);
        Node front = head.next;
        front.next = head;
        head.next = null;
        return newHead;
    }


}
