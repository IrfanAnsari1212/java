package CollectionFreameWork.List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.Vector;

public class VectorInjava {
    public static void main(String[] args) {
        Vector<Integer> numbers = new Vector<>(2);

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);



       // System.out.println(numbers);
        //System.err.println(numbers.size());
       // System.out.println(numbers.capacity());






        List<Integer> number =
    new ArrayList<>(Arrays.asList(10, 20, 30));

ListIterator<Integer> itr = number.listIterator();

while (itr.hasNext()) {
    int value = itr.next();

    if (value == 20) {
        itr.set(25);
        itr.add(27);
    }
}

System.out.println(number);
    }
}
