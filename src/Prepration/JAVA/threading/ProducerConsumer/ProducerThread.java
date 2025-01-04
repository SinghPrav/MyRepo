package Prepration.JAVA.threading.ProducerConsumer;

public class ProducerThread {
    SharedResource sharedResource;

    ProducerThread(SharedResource sharedResource) {
        this.sharedResource = sharedResource;
    }

    Thread thread = new Thread(() -> {
        try {
            Thread.sleep(2000);
        }catch (Exception e) {

        }
        for (int i = 1; i < 6; i++) {
            sharedResource.produce(i);
        }
    });
}
