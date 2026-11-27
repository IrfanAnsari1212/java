package CollectionFreameWork.CollectionMethods;

import java.util.*;

public class Demo {
    public static void main(String[] args) {
        List<String> language = Arrays.asList("java","javaScript","typeScript");



        // forEach()
        language.forEach(languages -> System.out.println(languages));


        List<Integer> numbers = new ArrayList<>(Arrays.asList(10,25,78,56,236,12));
        
        // removeIf()
        numbers.removeIf(num -> num % 2 != 0);
        System.out.println(numbers);

    }
    
}
