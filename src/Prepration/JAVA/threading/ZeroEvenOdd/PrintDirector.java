package Prepration.JAVA.threading.ZeroEvenOdd;

import java.util.function.*;

public class PrintDirector {
    SharedResource sharedResource;
    public PrintDirector(SharedResource sharedResource) {
        this.sharedResource = sharedResource;
    }

    public void zero(IntConsumer printNumber) throws InterruptedException {
        for (int i = 0; i < sharedResource.n; i++) {
            synchronized (sharedResource) {
                while(!sharedResource.isZero){
                    sharedResource.wait();
                }
                printNumber.accept(0);
                sharedResource.isZero=false;
                sharedResource.notifyAll();
            }
        }
    }

    public void even(IntConsumer printNumber) throws InterruptedException {
        for (int i = 2; i <= sharedResource.n; i += 2) {
            synchronized (sharedResource) {
                while(sharedResource.isZero || !sharedResource.isEven){
                    sharedResource.wait();
                }
                printNumber.accept(i);
                sharedResource.isEven=false;
                sharedResource.isOdd=true;
                sharedResource.isZero=true;
                sharedResource.notifyAll();
            }
        }
    }

    public void odd(IntConsumer printNumber) throws InterruptedException {
        for (int i = 1; i <= sharedResource.n; i += 2) {
            synchronized (sharedResource) {
                while(sharedResource.isZero || !sharedResource.isOdd){
                    sharedResource.wait();
                }
                printNumber.accept(i);
                sharedResource.isEven=true;
                sharedResource.isOdd=false;
                sharedResource.isZero=true;
                sharedResource.notifyAll();
            }
        }
    }
}
