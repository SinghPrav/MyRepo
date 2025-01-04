package Prepration.JAVA.threading.ProducerConsumer;

public class ConsumerThread {
    SharedResource sharedResource;

    ConsumerThread(SharedResource sharedResource) {
        this.sharedResource = sharedResource;
    }

    Thread thread = new Thread(() -> {
        for (int i = 1; i < 6; i++) {
            System.out.println("Consumed->>>>>" + sharedResource.consumeItem());
        }
    });
}
