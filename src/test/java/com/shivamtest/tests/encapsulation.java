package com.shivamtest.tests;

public class encapsulation {
    private String name;
    private int age;

    public encapsulation(String name, int age) {
        setName(name);
        setAge(age);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        this.age = age;
    }

    public static void main(String[] args) {
        encapsulation person = new encapsulation("Shivam", 25);
        person.setAge(26);
        System.out.println(person.getName() + " is " + person.getAge() + " years old");
    }
}
