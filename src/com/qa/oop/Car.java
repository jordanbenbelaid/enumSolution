package com.qa.oop;

public class Car {

    //attributes/fields
    private int wheels;
    private String make;
    private String colour;
    private int year;
    //constructors
    public Car(){}

    public Car(int wheels, String make, String colour, int year) {
        this.wheels = wheels;
        this.make = make;
        this.colour = colour;
        this.year = year;
    }

    //getters and setters

    public int getWheels() {
        return wheels;
    }

    public void setWheels(int wheels) {
        this.wheels = wheels;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    //extra methods/behaviours
    public void accelerate(){

    }

    public void decelerate(){

    }
}
