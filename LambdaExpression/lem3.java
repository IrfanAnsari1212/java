package LambdaExpression;

import java.util.function.*;

public class lem3 {
    public static void main(String[] args) {
        // (x + 3)

        Function<Integer, Integer> equation = x -> ((x + 2) * 3);
        System.out.println(equation.apply(2));

        Function<Integer, Integer> add2 = x -> x + 2;// f(x)
        Function<Integer, Integer> mul3 = x -> x * 3; //g(x)


        // ham aise kar sakte hai 
        int ans = mul3.apply(add2.apply(2));
        System.out.println(ans);


        // same chij ko ham  andthen() method se kar sakte hai 

        int ans2 = add2.andThen(mul3).apply(3);
        System.out.println(ans2);
        


    }
}
