package Prepration.JAVA.threading.condition;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class SharedResource {
    private boolean isAvailable = false;
    ReentrantLock reentrantLock = new ReentrantLock();
    Condition condition = reentrantLock.newCondition();

    public void produce() {
        try {
            reentrantLock.lock();
            System.out.println("Produce Lock acquired by: " + Thread.currentThread().getName());
            if(isAvailable){
                System.out.println("Produce waiting : " + Thread.currentThread().getName());
                condition.await();
            }
            isAvailable = true;
            condition.signal();
        } catch (Exception e) {

        } finally {
            reentrantLock.unlock();
            System.out.println("Produce Lock released by: " + Thread.currentThread().getName());

        }
    }

    public void consume() {
        try {
            Thread.sleep(1000);
            reentrantLock.lock();
            System.out.println("Consume Lock acquired by: " + Thread.currentThread().getName());
            if(!isAvailable) {
                System.out.println("Consume waiting : " + Thread.currentThread().getName());
                condition.await();
            }
            isAvailable = false;
            condition.signalAll();
        } catch (Exception e) {

        } finally {
            reentrantLock.unlock();
            System.out.println("Consume Lock released by: " + Thread.currentThread().getName());

        }
    }
}
