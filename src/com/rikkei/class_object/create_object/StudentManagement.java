package com.rikkei.class_object.create_object;

import com.rikkei.class_object.declare_class.Student;

public class StudentManagement {
    
    public static void main(String[] args) {
        Student sA = new Student(1, "Alice", 18);
        Student sB = new Student(2, "Bob", 18);

        System.out.println(sA); // Student [id=1, name=Alice, age=18]
        System.out.println(sB); // Student [id=2, name=Bob, age=18]
    }
}
