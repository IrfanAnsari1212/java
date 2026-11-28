package Streams;
import java.util.*;
import java.util.stream.Stream;
public class Demo {
    public static void main(String[] args) {
        List<Integer>list = new ArrayList<>(List.of(5,12,58,56,42));


        Stream<Integer> s = list.stream();
       s = s.filter(x-> x > 10);
        //s = s.filter(x -> x % 2 !=0);
        s= s.map(x -> x * 2);
        s.forEach(System.out :: println);

    }
}

