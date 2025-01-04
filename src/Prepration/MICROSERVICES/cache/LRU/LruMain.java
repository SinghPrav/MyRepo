package Prepration.MICROSERVICES.cache.LRU;

public class LruMain {
    public static void main(String[] args) {
        LRUDoublyLL lruDoublyLL = new LRUDoublyLL(3);
        lruDoublyLL.putNode(3,9);
        lruDoublyLL.putNode(5,25);
        lruDoublyLL.putNode(6,36);
        System.out.println("Get value from CacheMap: " + lruDoublyLL.getValue(5));
        lruDoublyLL.putNode(7,49);
        System.out.println("Get value from CacheMap: " + lruDoublyLL.getValue(3));
        lruDoublyLL.putNode(8,64);
        lruDoublyLL.display();
        System.out.println("Get value from CacheMap: " + lruDoublyLL.getValue(5));
        System.out.println("Get value from CacheMap: " + lruDoublyLL.getValue(7));
        System.out.println("Get value from CacheMap: " + lruDoublyLL.getValue(8));
        lruDoublyLL.display();
    }
}
