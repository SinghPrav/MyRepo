package Prepration.JAVA.threading.stampedlock;


public class StampedMain {
    public static void main(String[] args) {

        SharedResource sharedResource1 = new SharedResource();
        Thread thread1 = new Thread(() -> {
            sharedResource1.produce();
        });

        Thread thread3 = new Thread(() -> {
            sharedResource1.consume();
        });

        thread1.start();
        thread3.start();
    }

}
