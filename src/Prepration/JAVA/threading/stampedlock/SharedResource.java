package Prepration.JAVA.threading.stampedlock;

import java.util.concurrent.locks.StampedLock;

public class SharedResource {
    int a=10;
    StampedLock stampedLock = new StampedLock();

    public void produce() {
        long stamp = stampedLock.tryOptimisticRead();
        try {
            System.out.println("Take optimistic Lock acquired by: " + Thread.currentThread().getName());
            a = 11;
            Thread.sleep(6000);
            if(stampedLock.validate(stamp)) {
                System.out.println("Update value succesfully  " + Thread.currentThread().getName());

            }else {
                System.out.println("Rollback of work " + Thread.currentThread().getName());
                a = 10;
            }
        } catch (Exception e) {

        } finally {
            stampedLock.unlock(stamp);
            System.out.println("Stamped Read Lock released by: " + Thread.currentThread().getName());

        }
    }

    public void consume() {
        long stamp = stampedLock.writeLock();
        System.out.println("Stamped Write Lock acquired by: " + Thread.currentThread().getName());
        try {

            System.out.println("Performing  work: " + Thread.currentThread().getName());
            a = 9;

        } catch (Exception e) {

        } finally {
            stampedLock.unlock(stamp);
            System.out.println("Stamped Write Lock released by: " + Thread.currentThread().getName());

        }
    }
}
