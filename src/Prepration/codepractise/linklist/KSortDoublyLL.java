package Prepration.codepractise.linklist;

import java.util.PriorityQueue;
// K-sort a doubly linked list. Given a doubly linked list of size n where every node
// is at most k away from its target position, i.e.,
// a node at index i in the sorted order will be present in the range [i-k, i+k] in the given list.
// Sort the given doubly linked list and return the head of the sorted list.
public class KSortDoublyLL {
    public static void main(String[] args) {
        Node head = new Node(3);
        head.next = new Node(2);
        head.next.prev = head;
        head.next.next = new Node(1);
        head.next.next.prev = head.next;
        head.next.next.next = new Node(5);
        head.next.next.next.prev = head.next.next;
        int k = 2;
        printList(head);
        System.out.println();
        head = sortDoublyLL(head, k);
        printList(head);
    }


static Node sortDoublyLL(Node head, int k) {
        if (head == null) {
            return head;
        }

        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> a.data - b.data);
        Node dummy = new Node(0);  // Dummy node to simplify logic
        Node last = dummy;
        Node curr = head;

        // Add first k+1 elements to the priority queue
        for (int i = 0; curr != null && i <= k; i++) {
            pq.offer(curr);
            curr = curr.next;
        }

        // Process remaining elements
        while (!pq.isEmpty()) {
            Node minNode = pq.poll();

            // Connect to result list
            last.next = minNode;
            minNode.prev = last;
            last = minNode;

            // Add next element from input list if available
            if (curr != null) {
                pq.offer(curr);
                curr = curr.next;
            }
        }

        // Clean up connections
        last.next = null;
        if (dummy.next != null) {
            dummy.next.prev = null;
        }

        return dummy.next;
    }

    static void printList(Node curr) {
        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.next;
        }
    }

    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    static class NodeComparator implements java.util.Comparator<Node> {

        @Override
        public int compare(Node o1, Node o2) {
            return o1.data - o2.data;
        }
    }
}
