package Threading;

public class Demo {
    public static void main(String[] args) {
       Thread t1 = new Thread(()-> {
        while(!Thread.currentThread().isInterrupted()){
            System.out.println("Running");
        }
       }
        // () -> System.out.println("Thread i running")
        
       );

       t1.start();
       try {
        Thread.sleep(500);
       } catch (Exception e) {
        // TODO: handle exception
       }
       t1.interrupt();
       
    }
}
