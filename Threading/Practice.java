package Threading;

public class Practice {
    public static void main(String[] args) {
        


        // creating a thred worker
        Thread worker = new Thread(
            () -> {
                System.out.println("Worker1 is running");
            }
        );

        Thread worker2 = new Thread(
            () -> {
                System.out.println("Worker2 is running");
            }
        );

            worker.start();
            worker2.start();



    }
}
