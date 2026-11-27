package CollectionFreameWork.ComparablevsComparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Demo {
    public static void main(String[] args) {


List<Employee> employees  =new ArrayList<>();
employees.add(new Employee(103, "Irfan", 50000));
employees.add(new Employee(101, "Imran", 30000));

employees.add(new Employee(102, "Rahul", 40000));

/*
Sort employees by salary.

Java doesn't automatically know whether you want to sort by ID,name or salary
That's where Comparable and Comparator come in.
*/

Collections.sort(employees);
 System.out.println(employees);
        
    }
}


class Employee implements Comparable<Employee> {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary){
        this.id = id;
        this.name=name;
        this.salary=salary;

    }
    @Override 
    public int compareTo(Employee other){
        return Double.compare(this.salary, other.salary);
    }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', salary=" + salary + "}";
    }
}