package CollectionFreameWork;

import java.util.*;

public class whyCollection {
    public static void main(String[] args) {
        int[] numbers = new int[3];
        numbers[0] = 10;
        numbers[1] = 570;
        numbers[2] = 90;
        // what if we want to add another value ?
        // Array size is fixed...

        /*
         * 
         * The problem:
         * 1. Array size is fixed.
         * 2. Insertion and deletion require manual shifting in many situations.
         * 3. Arrays don't provide built-in methods for common operations such as
         * searching, sorting and removing elements.
         * 4. Arrays can store primitives directly, but Collections work with objects
         * (primitive values use wrapper classes).
         * 
         * 
         * Solution: Collections Framework
         */
        ArrayList<Integer> number = new ArrayList<>();
        number.add(10);
        number.add(30);
        number.add(15);
        number.add(17);
        number.add(166);
        number.add(168);

        /*
         * Here, you don't need to specify a fixed size. The ArrayList can grow
         * dynamically.
         * 
         * Important: Dynamic growth doesn't mean unlimited memory. It grows as needed,
         * subject to available memory and implementation limits.
         */
        System.out.println(number);

        Map<Integer, String> students = new HashMap<>();
        students.put(101, "Irfan");
        students.put(102, "Imran");

        students.put(103, "Rijwan");

        System.out.println(students);
        System.out.println(students.containsKey(101));

        students.remove(101);
        System.out.println(students);

        Collection<String> names = new ArrayList<>();

        names.add("Irfan");
        names.add("Rahul");
        names.add("Aman");

        System.out.println(names.size());
        System.out.println(names.contains("Irfan"));

        names.remove("Rahul");

        System.out.println(names);

        names.clear();

        System.out.println(names.isEmpty());

    }
}
