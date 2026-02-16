package Prepration.codepractise.linklist;
// Given the heads of two singly linked-lists headA and headB, return the node at which the two lists intersect.
// If the two linked lists have no intersection at all, return null.
public class IntersectionPointOfLinkedList {
        static class Node {
            int data;
            Node next;
            Node(int data) {
                this.data = data;
            }
        }
    public static void main(String[] args) {

        Node intersectionNode = new Node(4);
        intersectionNode.next = new Node(5);

        Node headA = new Node(1);
        headA.next = new Node(2);
        headA.next.next = intersectionNode;

        Node headB = new Node(8);
        headB.next = new Node(9);
        headB.next.next = new Node(10);
        headB.next.next.next = intersectionNode; // Intersection at node with value 3

        Node result = getIntersectionNode(headA, headB);
        if (result != null) {
            System.out.println("Intersection at node with value: " + result.data);
        } else {
            System.out.println("No intersection.");
        }
    }

 private static Node getIntersectionNode(Node headA, Node headB) {
     // Edge cases: if either list is null, no intersection possible
     if (headA == null || headB == null) {
         return null;
     }

     // Use two pointers to traverse both lists
     Node tempA = headA;
     Node tempB = headB;

     // Continue until both pointers meet (at intersection or both become null)
     while (tempA != tempB) {
         // When reaching the end of a list, switch to the head of the other list
         tempA = (tempA == null) ? headB : tempA.next;
         tempB = (tempB == null) ? headA : tempB.next;
     }

     // Return the intersection node (or null if no intersection)
     return tempA;
 }

}
