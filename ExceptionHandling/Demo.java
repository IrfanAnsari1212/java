package ExceptionHandling;

public class Demo {
    public static void main(String[] args) {
        // exception
        int a = 10;
       // int result = a / 0;//Exception in thread "main" java.lang.ArithmeticException: / by zero at ExceptionHandling.Demo.main(Demo.java:7)
            int result= a/2;
        //System.out.println(result);

        //how to handle exception 

        int A = 10;
        try {
        
            int ans= A / 0;
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e);
        }
        System.out.println("Out of try and catch block");
    }

}
