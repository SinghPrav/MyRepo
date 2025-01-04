package Prepration.JAVA.threading.reentrant;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantMain {
    public static void main(String[] args) {
        ReentrantLock reentrantLock = new ReentrantLock();
        SharedResource sharedResource1 = new SharedResource();
        Thread thread1 = new Thread(()-> {
            sharedResource1.produce(reentrantLock);
        });

        SharedResource sharedResource2 = new SharedResource();
        Thread thread2 = new Thread(()-> {
            sharedResource2.produce(reentrantLock);
        });

        thread1.start();
        thread2.start();
    }

}
