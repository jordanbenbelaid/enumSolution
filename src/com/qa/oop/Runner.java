package com.qa.oop;

import java.util.ArrayList;

public class Runner {
    public static void main(String[] args) {
        Person personOne = new Person("Jordan", 28, true);
        System.out.println(personOne.count);

        Person personTwo = new Person();
        System.out.println(personTwo.count);

        System.out.println(personOne);

        Person.doSomething();

    }
}
