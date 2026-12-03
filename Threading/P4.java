package Threading;

public class P4 {
    public static void main(String[] args) {
        Runnable task = () ->{
            System.out.println("task is running via  " + Thread.currentThread().getName());
        };

        Thread t1= new Thread( task, "  worker-run() ");
        Thread t2 = new Thread( task,"worker-start()  ");

        t1.run();
        t2.start();
    }
}
