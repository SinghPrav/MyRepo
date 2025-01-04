package Prepration.JAVA.threading.threadpool;


public class CompletableFutureTest {
    public static void main(String[] args) {
        completableFurureTask();

    }

    static void completableFurureTask() {
        java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = new java.util.concurrent.ThreadPoolExecutor(2, 4, 10,
                java.util.concurrent.TimeUnit.MINUTES, new java.util.concurrent.ArrayBlockingQueue<>(2), java.util.concurrent.Executors.defaultThreadFactory(),
                new java.util.concurrent.ThreadPoolExecutor.AbortPolicy());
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
