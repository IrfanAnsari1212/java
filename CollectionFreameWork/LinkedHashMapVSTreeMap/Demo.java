package CollectionFreameWork.LinkedHashMapVSTreeMap;

import java.util.Map;
import java.util.TreeMap;

public class Demo {
    public static void main(String[] args) {
        Map<Integer, String> map = new TreeMap<>();

map.put(103, "Amit");
map.put(101, "Irfan");
map.put(102, "Rahul");

System.out.println(map);//{101=Irfan, 102=Rahul, 103=Amit}


/*
Although we inserted 103 first, TreeMap automatically maintains sorted key order.
How does TreeMap maintain sorting?
By default, it uses the natural ordering of keys.

For example:
- Integer → ascending numerical order.
- String → lexicographical order.






3. Important differences
Feature	LinkedHashMap	TreeMap
Internal structure	Hash table + linked list	Red-Black Tree
Ordering	Insertion/access order	Sorted keys
Null key	One allowed	Generally not allowed with natural ordering
Null values	Allowed	Allowed
Performance	Average O(1)	O(log n)
Thread-safe	No	No

Senior developer advice: Don't use TreeMap simply because you want predictable ordering. If insertion order is sufficient, LinkedHashMap is generally a better fit. Use TreeMap when you actually need sorted keys, range queries, or navigation operations such as higherKey() and floorKey().


*/
    }
}
