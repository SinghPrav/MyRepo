package Prepration.DSpattern.binaryTreeTraversal;

import java.util.ArrayList;
import java.util.List;

public class PreInPostLevelOrder {
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }
    static void postOrder(Node root, List<Integer> list) {
        if(root == null) {
            return;
        }
        postOrder(root.left, list);
        postOrder(root.right, list);
        list.add(root.data);
    }

    static void preOrder(Node root, List<Integer> list) {
        if(root == null) {
            return;
        }
        list.add(root.data);
        preOrder(root.left, list);
        preOrder(root.right, list);
    }
    static void inOrder(Node root, List<Integer> list) {
        if(root == null) {
            return;
        }
        inOrder(root.left, list);
        list.add(root.data);
        inOrder(root.right, list);
    }

    static void printList(List<Integer> list) {
        // Iterate through the list
        // and print each element
        for (int num : list) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
                /*
                    1
                 2       3
               4    5   6  7
                * */
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        System.out.print("Postorder traversal: ");
        List<Integer> list = new ArrayList<>();
        postOrder(root, list);
        printList(list);
        list.clear();
        System.out.print("Preorder traversal: ");
        preOrder(root, list);
        printList(list);
        list.clear();
        System.out.print("Inorder traversal: ");
        inOrder(root, list);
        printList(list);
    }
}
