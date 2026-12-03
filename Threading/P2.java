package Threading;

public class P2 {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        /*
        only a Java object has been created. The thread has not started yet.
        
        
        */

        t1.setName("thread-1");
        
        t1.start();// here thread is started 
    }
}



//creating a thread via extending Thread 



class MyThread extends  Thread{
    @Override 
    public void run(){
        System.out.println("Thread is running       " + Thread.currentThread().getName());
    }
}