package Prepration.JAVA.threading.readwritelock;

import Prepration.JAVA.threading.readwritelock.SharedResource;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteMain {
    public static void main(String[] args) {
        ReadWriteLock readWriteLock = new ReentrantReadWriteLock() {
        };
        SharedResource sharedResource1 = new SharedResource();
        Thread thread1 = new Thread(() -> {
            sharedResource1.produce(readWriteLock);
        });

        Thread thread2 = new Thread(() -> {
            sharedResource1.produce(readWriteLock);
        });

        SharedResource sharedResource2 = new SharedResource();
        Thread thread3 = new Thread(() -> {
            sharedResource2.consume(readWriteLock);
        });

        thread1.start();
        thread2.start();
        thread3.start();
    }

}
