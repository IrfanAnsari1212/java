package CollectionFreameWork.Set;

import java.util.*;

public class SetInt {
    public static void main(String[] args) {
        Set<Integer> num = new HashSet<>();
        num.add(10);
        num.add(20);
        num.add(60);
        num.add(30);
        num.add(140);

        Integer num2 = 140;
        Integer num3 = 140;

        System.out.println(num2 == num3); // false
        System.out.println(num2.equals(num3)); // true

       // String a = new String("Irfan");
        //String b = new String("Irfan");

        //System.out.println(a == b); // false
        //System.out.println(a.equals(b)); // true
        //System.out.println(num2.hashCode());
        //System.out.println(num);





 String a = "FB";
String b = "Ea";

System.out.println(a.hashCode());//2236
System.out.println(b.hashCode()); //2236


System.out.println(a.equals(b));//false

//So they are different objects logically, despite having the same hash code.

//Important: Same hash code does not mean duplicate elements.


    }
}
