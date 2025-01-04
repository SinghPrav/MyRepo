package Prepration.JAVA.threading.readwritelock;

import java.util.concurrent.locks.ReadWriteLock;

public class SharedResource {
    private boolean isAvailable = false;


    public void produce(ReadWriteLock readWriteLock) {
        try {

            readWriteLock.readLock().lock();
            System.out.println("Read Lock acquired by: " + Thread.currentThread().getName());
            isAvailable = true;
            Thread.sleep(8000);
        } catch (Exception e) {

        } finally {
            readWriteLock.readLock().unlock();
            System.out.println("Read Lock released by: " + Thread.currentThread().getName());

        }
    }

    public void consume(ReadWriteLock readWriteLock) {
        try {

            readWriteLock.writeLock().lock();
            System.out.println("Write Lock acquired by: " + Thread.currentThread().getName());
            isAvailable = false;
        } catch (Exception e) {

        } finally {
            readWriteLock.writeLock().unlock();
            System.out.println("Write Lock released by: " + Thread.currentThread().getName());

        }
    }
}