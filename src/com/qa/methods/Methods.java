package com.qa.methods;

import java.util.Scanner;

public class Methods {

    public static void main(String[] args) {
//        doSomething();
//        doSomethingString();
//        System.out.println(doSomethingString());
//        doSomethingParameters(10, 20);
        System.out.println(getString("What is your name"));


//        Scanner scan = new Scanner(System.in);
//
//        System.out.println("what is your name");
//        String name = scan.next();
//        System.out.println(name);

        System.out.println(getString("What is your name?"));
    }

    public static String getString(String prompt){
        System.out.println(prompt);
        Scanner s = new Scanner(System.in);
        return s.nextLine();
    }

    //void
    public static void doSomething(){
        System.out.println("Hello Jordan");
        int x = 10;
        x = x+5;
    }

    //return type
    public static String doSomethingString(){
        String name = "Jordan";
        return name;
    }

    //parameter
    public static void doSomethingParameters(int x, int y){
        int total = x + y;
        System.out.println(total);
    }
}
