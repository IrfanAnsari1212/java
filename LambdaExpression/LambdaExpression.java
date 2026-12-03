package LambdaExpression;

import java.util.*;

public class LambdaExpression {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();

        list.add(new Student("Aditya", 101, 85));
        list.add(new Student("Rohit", 102, 89));
        list.add(new Student("Rohan", 103, 93));
        list.add(new Student("Sonu", 104, 98));

        Collections.sort(list, (s1, s2) -> s1.marks - s2.marks);

        for (Student s : list) {
            System.out.println(s.name + " , " + s.rollNo + " , " + s.marks);
        }

    }
}

class Student {
    String name;
    int rollNo;
    int marks;

    public Student(String name, int rollNo, int marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }
}