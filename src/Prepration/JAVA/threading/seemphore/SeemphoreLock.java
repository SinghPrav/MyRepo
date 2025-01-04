package Prepration.JAVA.threading.seemphore;


public class SeemphoreLock {
    public static void main(String[] args) {

        SharedResource sharedResource1 = new SharedResource();
        Thread thread1 = new Thread(() -> {
            sharedResource1.produce();
        });

        Thread thread2 = new Thread(() -> {
            sharedResource1.produce();
        });

        Thread thread3 = new Thread(() -> {
            sharedResource1.produce();
        });

        Thread thread4 = new Thread(() -> {
            sharedResource1.produce();
        });

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
    }
}
