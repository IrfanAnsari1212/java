package Threading;

public class RunandStart {
   public static void main(String[] args) {
    Thread worker = new Thread(() ->{
        System.out.println(
            "Current thread is : "
            + Thread.currentThread().getName()
        );
    }, "Worker -1"
);

 worker.run();
 worker.start();





   } 
}
