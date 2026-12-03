package Threading;

public class P3 {
    public static void main(String[] args) {
        MyRunnable task = new MyRunnable();
        Thread t1 = new Thread(task);

        t1.start();

        Runnable task2 = () ->{
            System.out.println("hello task");
        };

     Thread t2 = new Thread(task2);
     t2.start();
    }
}


class MyRunnable implements  Runnable{
    @Override 
    public  void run(){
        System.out.println("Thread running    ");
    }
}
