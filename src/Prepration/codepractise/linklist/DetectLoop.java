package Prepration.codepractise.linklist;
//https://www.youtube.com/watch?v=2Kd0KKmmHFc
// Detect loop in linked list using Floyd’s Cycle Detection Algorithm (Tortoise and Hare Algorithm)
public class DetectLoop {
    Node head;

    public static void main(String[] args) {
        int a[] = {2, 5, 7, 9, 11};
        DetectLoop link = new DetectLoop();
        for (int i = 0; i < a.length; i++) {
            insertLink(link, a[i]);
        }
        link.head.next.next= link.head;
     //   printList(link);
       boolean isLoop = detectLoopInList(link);
        System.out.println("Loop detected: "+ isLoop);
    }

    static DetectLoop insertLink(DetectLoop link, int value) {
        Node newNode = new Node(value);
        if (link.head == null) {
            link.head = newNode;
        } else {
            Node lastNode = link.head;
            while (lastNode.next != null) {
                lastNode = lastNode.next;
            }
            lastNode.next = newNode;
        }
        return link;
    }

    static void printList(DetectLoop link) {
        Node currentNode = link.head;
        while (currentNode != null) {
            System.out.print(currentNode.data + "->");
            currentNode = currentNode.next;
        }
    }

    static boolean detectLoopInList(DetectLoop link) {
        Node slowPtr = link.head;
        Node fastPtr = link.head;
        while (fastPtr != null && fastPtr.next!=null) {
            slowPtr = slowPtr.next;
            fastPtr = fastPtr.next.next;
            if(slowPtr == fastPtr) {
              return true;
            }
        }
        return false;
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
