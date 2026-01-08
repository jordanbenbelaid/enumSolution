package com.qa.genericcoll;

public class Person {

    public static void doSomething(){
        System.out.println("Hellos");
    }
    //attributes
    private String name;
    private int age;
    private boolean wearsGlasses;
    public static int count;

    //constructor(s)
    public Person(){
        this.count++;
    }

    public Person(String name, int age, boolean wearsGlasses){
        this.name = name;
        this.age = age;
        this.wearsGlasses = wearsGlasses;
        this.count++;
    }

    //getters and setters
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age < 18){
            System.out.println("You cant use this sorry");
        } else {
            this.age = age;
        }
    }

    public boolean isWearsGlasses() {
        return wearsGlasses;
    }

    public void setWearsGlasses(boolean wearsGlasses) {
        this.wearsGlasses = wearsGlasses;
    }
    //methods/behaviours
    public String speak(String words){
        return words;
    }


    //tostring

    @Override
    public String toString() {
        return  "name: " + name +
                ", age: " + age +
                ", wearsGlasses: " + wearsGlasses;
    }
}
