package com.qa.enhancedloop;

import java.util.ArrayList;

public class LoopPractice {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("jordan");
        names.add("calum");
        names.add("norbs");
        names.add("owen");
        names.add("amy");


        for(String name : names){
            System.out.println("Hello " + name);
        }

    }
}
