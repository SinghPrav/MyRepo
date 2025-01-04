package Prepration.JAVA.threading.threadpool;
import java.util.concurrent.*;
public class TestThreadPoolEx {
    public static void main(String[] args) {
        runnableTest();
        callableTest();

    }

    static void runnableTest() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 4, 10,
                TimeUnit.MINUTES, new ArrayBlockingQueue<>(2), Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy());
        Future<?> futureobj = threadPoolExecutor.submit(() -> {
            try {
                Thread.sleep(7000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("This is task to be submitted: " + Thread.currentThread().getName());
        });
        System.out.println("Is Done: " + futureobj.isDone());
        try {
            futureobj.get(2, TimeUnit.SECONDS);
        } catch (Exception e) {
            System.out.println("Time out happened");
        }

        try {
            futureobj.get();
        } catch (Exception e) {
            System.out.println("Future get ex");
        }
        System.out.println("Is Done: " + futureobj.isDone());
        System.out.println("Is Cancelled: " + futureobj.isCancelled());
    }

    static void callableTest() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 4, 10,
                TimeUnit.MINUTES, new ArrayBlockingQueue<>(2), Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy());
        Future<java.util.List<Integer>> futureobj = threadPoolExecutor.submit(() -> {
            java.util.List<Integer> outList = new java.util.ArrayList<>();
            outList.add(300);
            System.out.println("Callable This is task to be submitted: " + Thread.currentThread().getName());
            return outList;
        });
        System.out.println("Is Done: " + futureobj.isDone());
        try {
            java.util.List<Integer> result = futureobj.get();
            System.out.println("Result : " + result.get(0));
        } catch (Exception e) {
            System.out.println("Time out happened");
        }

        try {
            futureobj.get();
        } catch (Exception e) {
            System.out.println("Future get ex");
        }
        System.out.println("Is Done: " + futureobj.isDone());
        System.out.println("Is Cancelled: " + futureobj.isCancelled());
    }
}
