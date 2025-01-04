package Prepration.MICROSERVICES.cache.LRU;

public class LRUDoublyLL {
    private java.util.Map<Integer, Node> cacheMap = new java.util.HashMap<>();
    private int capacity;
    private Node head, tail;

    class Node {
        Node prev;
        Node next;
        int key;
        int value;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }

        public Node() {
        }
    }

    LRUDoublyLL(int capacity) {
        this.capacity = capacity;
        this.head = new Node();
        this.tail = new Node();
        head.next = tail;
        tail.prev = head;
    }

    void addNode(Node node) {
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }

    void removeNode(Node node) {
        Node prevNodeOfCurrent = node.prev;
        Node nextNodeOfCurrent = node.next;
        prevNodeOfCurrent.next = nextNodeOfCurrent;
        nextNodeOfCurrent.prev = prevNodeOfCurrent;
    }

    void moveToHead(Node node) {
        removeNode(node);
        addNode(node);
    }


    Node popTailNode() {
        Node leastRecentNode = tail.prev;
        removeNode(leastRecentNode);
        return leastRecentNode;
    }

    int getValue(int key) {
        Node node = cacheMap.get(key);
        if (node == null)
            return -1;
        moveToHead(node);
        return node.value;
    }

    void putNode(int key, int value) {
        if (cacheMap.containsKey(key)) {
            Node node = cacheMap.get(key);
            removeNode(node);
        }
        Node newNode = new Node(key, value);
        cacheMap.put(key, newNode);
        addNode(newNode);
        if (cacheMap.size() > capacity) {
            Node popNodeFromTail = popTailNode();
            cacheMap.remove(popNodeFromTail.key);
        }
    }

    void display() {
      /* while (head != null && head.next != null) {
           System.out.println("HEAD: " + head.key + " and Value:  "+head.value);
           head= head.next;
       }*/
        for (java.util.Map.Entry<Integer, Node> integerNodeEntry : cacheMap.entrySet()) {
            System.out.println("Elemets: " + integerNodeEntry.getKey() + " and Value:  " + integerNodeEntry.getValue().value);
        }
    }
}
