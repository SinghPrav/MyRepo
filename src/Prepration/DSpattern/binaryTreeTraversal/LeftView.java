package Prepration.DSpattern.binaryTreeTraversal;

import java.util.ArrayList;
import java.util.List;

public class LeftView {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    static List<Integer> leftViewPrint(Node root) {
        List<Integer> list = new ArrayList<>();
        recursionLeft(root, 0, list);
        return list;
    }

    static void recursionLeft(Node root, int level, List<Integer> res) {
        if (root == null) return;
        if (res.size() == level) {
            res.add(root.data);
        }
        recursionLeft(root.left, level + 1, res);
        recursionLeft(root.right, level + 1, res);
    }

    public static void main(String[] args) {
                    /*
                      1
                 2         3
               4    5    9   10
                8     6
                * */
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.left.left.right = new Node(8);
        root.left.left.right.right = new Node(6);
        root.right = new Node(3);
        Node right = new Node(10);
        root.right.right = right;
        root.right.left = new Node(9);
        System.out.print("Left view : ");

        List<Integer> leftViewList = leftViewPrint(root);
        for (int le = 0; le < leftViewList.size(); le++) {
            System.out.print(leftViewList.get(le) + ", ");
        }
    }
}
