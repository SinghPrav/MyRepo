package Prepration.JAVA.threading.ProducerConsumer;

import java.util.LinkedList;
import java.util.Queue;

public class SharedResource {
    private Queue<Integer> sharedMsgQueue;
    private int bufferSize;

    SharedResource(int bufferSize) {
        sharedMsgQueue = new LinkedList<>();
        this.bufferSize = bufferSize;
    }

    public synchronized void produce(int item) {
        try {
            while (sharedMsgQueue.size() == bufferSize) {
                System.out.println("Queue is full waiting for consumer : ");
                wait();
            }
        } catch (Exception e) {

        }
        sharedMsgQueue.add(item);
        System.out.println("In Producer Added item: " + item);
        notify();
    }

    public synchronized int consumeItem() {
        while (sharedMsgQueue.isEmpty()) {
            System.out.println("Waiting for producer to produce item in Queue ");
            try {
                wait();
            } catch (Exception e) {
            }
        }
        int item = sharedMsgQueue.poll();
        System.out.println("In Consumer consumed item : " + item);
        notify();
        return item;
    }

}
