package Prepration.JAVA.threading.ProducerConsumer;

import java.util.ArrayList;
import java.util.List;

public class ProducerConsumerTest {
    public static void main(String[] args) {
        List<String> items = new ArrayList<>();
        SharedResource sharedResource = new SharedResource(3);
        System.out.println("Main thread started...."+ Thread.currentThread().getName());
        ProducerThread producerThread = new ProducerThread(sharedResource);
        producerThread.thread.start();

        ConsumerThread consumerThread = new ConsumerThread(sharedResource);
        consumerThread.thread.start();

        System.out.println("Main thread finished...."+ Thread.currentThread().getName());

    }
}
