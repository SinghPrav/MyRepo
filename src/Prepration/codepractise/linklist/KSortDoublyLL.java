package Prepration.codepractise.linklist;

import java.util.PriorityQueue;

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
        PriorityQueue<Node> pq = new PriorityQueue<>(new NodeComparator());
        Node newHead = null, last = null;
        for (int i = 0; head != null && i <= k; i++) {
            pq.add(head);
            head = head.next;
        }
        while (!pq.isEmpty()) {

            if (newHead == null) {
                newHead = pq.poll();
                newHead.prev = null;

                // 'last' points to the last node
                // of the result sorted list so far
                last = newHead;
            } else {
                last.next = pq.poll();
                last.next.prev = last;
                last = last.next;
            }

            // if there are more nodes left in
            // the input list
            if (head != null) {
                pq.add(head);
                head = head.next;
            }
        }

        // making 'next' of last node point to NULL
        last.next = null;

        // new head of the required sorted DLL
        return newHead;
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
