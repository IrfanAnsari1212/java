package Streams;

import java.util.*;
import java.util.stream.Stream;

public class IntermediateOperation {
    public static void main(String[] args) {
        List<Integer> li = new ArrayList<>(List.of(10, 12, 58, 46, 01, 65, 8, 5, 64, 9));

        li.stream()
                .filter(x -> x > 10)
                .map(x -> x + 2)
                // .forEach(System.out::println);
                .toList()

                .forEach(System.out::println);

        // terminal operations

        /*
         * filter()
         * map()
         * toList()
         * 
         */

    }
}
