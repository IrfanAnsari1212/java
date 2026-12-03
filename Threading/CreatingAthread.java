package Threading;

public class CreatingAthread {
    public static void main(String[] args) {
        MyThreads t1 = new MyThreads();

        t1.setName("t1");

        t1.start();

        Runnable task = () -> {
            System.out.println("Processing order");

        };
        Thread worker = new Thread(task);
        worker.start();

        System.out.println(
                "Main threads is running   "
                        + Thread.currentThread().getName());
    }
}

// by extending Threads

class MyThreads extends Thread {
    @Override
    public void run() {
        System.out.println("Thread is running via extending" + Thread.currentThread().getName());
    }
}
