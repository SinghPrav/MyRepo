package Prepration.codepractise.linklist;

// Reverse nodes of a linked list in groups of size k.
// If the number of nodes is not a multiple of k then left-out nodes in the end should remain as it is.
public class ReverseGroupOfLinkList {
    public static void main(String[] args) {

        // Creating a sample singly linked list:
        // 1 -> 2 -> 3 -> 4 -> 5 -> 6
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        head.next.next.next.next.next = new Node(6);
        head.next.next.next.next.next.next = new Node(7);
        head.next.next.next.next.next.next.next = new Node(8);

        head = reverseKGroup(head, 3);
        printList(head);
    }

    static Node kthNode(Node head, int k) {
        Node curr = head;
        while(curr!= null && k > 1) {
            curr = curr.next;
            k--;
        }
        return curr;
    }

    static Node reverseKGroup(Node head, int k) {
            if (head == null || k <= 1) {
                return head;
            }

            // Dummy node to simplify edge cases
            Node dummy = new Node(0);
            dummy.next = head;
            Node prevGroup = dummy;

            while (true) {
                Node kthNode = kthNode(prevGroup.next, k);

                // If we don't have k nodes left, we're done
                if (kthNode == null) {
                    break;
                }

                // Save the start of next group
                Node nextGroup = kthNode.next;

                // Reverse current group
                Node prev = nextGroup;
                Node curr = prevGroup.next;

                while (curr != nextGroup) {
                    Node next = curr.next;
                    curr.next = prev;
                    prev = curr;
                    curr = next;
                }

                // Connect with previous group
                Node temp = prevGroup.next;
                prevGroup.next = kthNode;
                prevGroup = temp;
            }
            return dummy.next;
        }

    static void printList(Node head) {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.next;
        }
        System.out.println();
    }

    static class Node {

        int data;
        Node next;

        // Constructor
        Node(int d) {
            data = d;
            next = null;
        }
    }
}