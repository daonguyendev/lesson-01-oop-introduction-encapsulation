package com.rikkei.class_object.constructor;

public class Person {
    public int id;
    public String name;
    public int age;

    public Person() {
    }

    public Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}
