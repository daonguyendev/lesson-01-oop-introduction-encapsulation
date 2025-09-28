package com.rikkei.encapsulation;

public class StudentManagement {

    public static void main(String[] args) {
        Student sA = new Student(1, "Alice", 18);
        System.out.println(sA.getName()); // "Alice"

        sA.setName("Carol");
        System.out.println(sA.getName()); // "Carol"
    }
}
