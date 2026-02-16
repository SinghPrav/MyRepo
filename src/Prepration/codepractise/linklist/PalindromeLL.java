package Prepration.codepractise.linklist;
// Check if a linked list is a palindrome.
// Given the head of a singly linked list, return true if it is a palindrome or false otherwise.
public class PalindromeLL {
    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(2);
        head.next.next.next = new Node(1);
        isPalindrome(head);
    }

    private static void isPalindrome(Node head) {
        if (head == null) {
            System.out.println(true);
            return;
        }

        Node slow = head;
        Node fast = head;

        // Find the middle of the linked list
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse the second half of the linked list
        Node prev = null;
        Node curr = slow;
        while (curr != null) {
            Node nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }

        // Compare the first half and the reversed second half
        Node left = head;
        Node right = prev; // 'prev' is now the head of the reversed second half
        boolean isPalindrome = true;
        while (right != null) {
            if (left.data != right.data) {
                isPalindrome = false;
                break;
            }
            left = left.next;
            right = right.next;
        }

        System.out.println("Is planindrome::-> "+isPalindrome);
    }

    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
        }
    }
}
