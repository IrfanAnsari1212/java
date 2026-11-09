package CollectionFreameWork.List;
import java.util.*;
public class listInterface {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();

        // adding element using add();
        names.add("Irfan");
        names.add("Imran");
        names.add("Rijwanan");
        names.add("Asfak");
            System.out.println("this name is from add method:"+ names);
        // Addidng at dspecific index
        names.add(1, "Khushbun Dii");

                    System.out.println("this name is after  add element at specific index  method:"+ names);


                    //Accesing element 
                    System.out.println(names.get(1));// Khushbun dii

                    // replacing element 
                    names.set(3, "Suhel");

                    //finding index
                    System.out.println(names.indexOf("Suhel"));

                    names.remove(0);
                    System.out.println(names);
    }
}
