package Streams;

import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

public class CollectInterFcIn {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(10, 12, 45, 32, 556, 45));
        List<Integer> list2 = list.stream()
                .map(x -> x + 1)
                .collect(Collectors.toList());

        System.out.println(list2);

    }
}
