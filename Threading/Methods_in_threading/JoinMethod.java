package Threading.Methods_in_threading;

public class JoinMethod {
    public static void main(String[] args) throws InterruptedException{

        Thread t1 = new Thread(()->{
            try {
                Thread.sleep(2000);
            } catch (Exception e) {
                Thread.currentThread().interrupt();
                return;
                // TODO: handle exception
            }
            System.out.println("t1 finished");
        });

        t1.start();
        //t1.join();// here main thread wll wait and will excute after t1 finished 


        System.out.println("main finished ");
        
    }
}
