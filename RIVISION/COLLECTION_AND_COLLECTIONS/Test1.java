package RIVISION.COLLECTION_AND_COLLECTIONS;

import java.util.*;

public class Test1 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(Arrays.asList(30, 10, 20));

        Collections.sort(numbers);
        System.out.println("Sorted: " + numbers); // Prints [10, 20, 30]

        Collections.reverse(numbers);
        System.out.println("Reversed: " + numbers); // Prints [30, 20, 10]
    }
}