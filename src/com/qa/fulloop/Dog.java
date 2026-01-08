package com.qa.fulloop;

public class Dog extends Animal{

    private String name;
    private int age;

    public Dog(){}
    public Dog(int noOfLegs, boolean hasFur, String name, int age) {
        super(noOfLegs, hasFur);
        this.name = name;
        this.age = age;
    }

    @Override
    public String speak(){
        return "Woof";
    }
}
