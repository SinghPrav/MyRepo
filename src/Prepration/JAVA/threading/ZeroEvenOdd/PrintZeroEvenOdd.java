package Prepration.JAVA.threading.ZeroEvenOdd;

public class PrintZeroEvenOdd {
    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource();
        sharedResource.isEven = false;
        sharedResource.isZero = true;
        sharedResource.isOdd = true;
        sharedResource.n = 10;
        PrintZeroEvenOdd printZeroEvenOdd = new PrintZeroEvenOdd();
        printZeroEvenOdd.applySingleClassThread(sharedResource);
    }

    private void applySingleClassThread (SharedResource sharedResource){
        PrintDirector printDirector = new PrintDirector(sharedResource);
        Thread zeroThread = new Thread(()-> {
            try {
                printDirector.zero((a)-> System.out.println("Zero print:-> "+a));

            }catch (Exception e){

            }
        });
        Thread oddThread = new Thread(()-> {
            try {
                printDirector.odd((a)-> System.out.println("Odd print:-> "+a));
            }catch (Exception e){

            }
        });
        Thread evenThread = new Thread(()-> {
            try {
                printDirector.even((a)-> System.out.println("Even print:-> "+a));
            }catch (Exception e){

            }
        });
        zeroThread.start();
        oddThread.start();
        evenThread.start();
        try {
            zeroThread.join();
            oddThread.join();
            evenThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
