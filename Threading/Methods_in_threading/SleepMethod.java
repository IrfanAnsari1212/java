package Threading.Methods_in_threading;

public class SleepMethod {
    public static void main(String[] args) {
        System.out.println("Start");

        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            Thread.currentThread().interrupt();
            // TODO: handle exception
        }
        System.out.println("end");
    }
}
