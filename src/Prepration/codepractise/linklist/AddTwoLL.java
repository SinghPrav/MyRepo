package Prepration.codepractise.linklist;
// Add two numbers represented by linked lists.
// You are given two non-empty linked lists representing two non-negative integers.
// The digits are stored in reverse order,
// and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.
public class AddTwoLL {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    public static void main(String[] args) {
        Node l1 = new Node(2);
        l1.next = new Node(4);
        l1.next.next = new Node(3);
        Node l2 = new Node(5);
        l2.next = new Node(6);
        l2.next.next = new Node(4);
        Node result = addTwoNumbers(l1, l2);
        printList(result);
    }
    static void printList(Node result) {
       Node temp = result;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
    }
    private static Node addTwoNumbers(Node l1, Node l2) {
            Node dummyHead = new Node(0);
            Node current = dummyHead;
            int carry = 0;
            Node temp1 = l1, temp2 = l2;
            while (temp1 != null || temp2 != null ) {
                int sum = carry;
                if (temp1 != null) {
                    sum += temp1.data;
                    temp1 = temp1.next;
                }
                if (temp2 != null) {
                    sum += temp2.data;
                    temp2 = temp2.next;
                }
                carry = sum / 10;
                current.next = new Node(sum % 10);
                current = current.next;
            }
        return dummyHead.next;
    }
}
