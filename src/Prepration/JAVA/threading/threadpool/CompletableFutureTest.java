package Prepration.JAVA.threading.threadpool;


import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import static java.util.concurrent.Executors.defaultThreadFactory;

public class CompletableFutureTest {
    public static void main(String[] args) {
        completableFurureTask();

    }

    static void completableFurureTask() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 4, 10,
                TimeUnit.MINUTES, new ArrayBlockingQueue<>(2), defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy());
        java.util.concurrent.CompletableFuture<String> futureobj = java.util.concurrent.CompletableFuture.supplyAsync(() -> {
            return "Task completed";
        }, threadPoolExecutor);
        System.out.println("Is Done: " + futureobj.isDone());
        try {
            ;
            System.out.println("Future Completable : " + futureobj.get());
        } catch (Exception e) {
            System.out.println("Future get ex");
        }

        System.out.println("Is Done: " + futureobj.isDone());
        System.out.println("Is Cancelled: " + futureobj.isCancelled());
    }

}
