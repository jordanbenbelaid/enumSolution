package com.qa.fulloop;

public abstract class Animal{

    private int noOfLegs;
    private boolean hasFur;

    public abstract String eat(String food);

    public Animal(){}
    public Animal(int noOfLegs, boolean hasFur) {
        this.noOfLegs = noOfLegs;
        this.hasFur = hasFur;
    }

    //method
    public String speak(){
        return "Speak";
    }
}
