package Prepration.DSpattern.binaryTreeTraversal;

import kotlin.Pair;

import java.util.*;

public class BottomView {
   static class Node {
        int data;
        Node left;
        Node right;

        // Constructor to initialize
        // the node with a value
        public Node(int val) {
            data = val;
            left = null;
            right = null;
        }
    }

    static List<Integer> bottomViewPrint(Node root) {
        List<Integer> ans = new ArrayList<>();
        if(root == null) return ans;
        Map<Integer, Integer> map = new TreeMap<>();
        Queue<Pair<Node,Integer>> queue = new LinkedList<>();
        queue.add(new Pair<>(root, 0));
        while (!queue.isEmpty()){
            Pair<Node, Integer> pair = queue.poll();
            Node node = pair.getFirst();
            int line = pair.getSecond();
            map.put(line, node.data);
            if(node.left != null) {
                queue.add(new Pair<>(node.left, line -1));
            }
            if(node.right != null) {
                queue.add(new Pair<>(node.right, line +1));
            }
        }
        for (Map.Entry<Integer, Integer> entry: map.entrySet()) {
            ans.add(entry.getValue());
        }
        return ans;
    }


    public static void main(String[] args) {
         /*
                      1
                  2       3
               4     10 9   11
                  5
                      6

                 */
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(10);
        root.left.left.right = new Node(5);
        root.left.left.right.right = new Node(6);
        root.right = new Node(3);
        root.right.right = new Node(10);
        root.right.left = new Node(9);
        System.out.print("Bottom view : ");

        List<Integer> leftViewList = bottomViewPrint(root);
        for (int le = 0; le < leftViewList.size(); le++) {
            System.out.print(leftViewList.get(le) + ", ");
        }
    }
}
