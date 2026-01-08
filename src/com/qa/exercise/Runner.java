package com.qa.exercise;

public class Runner {

    public static void main(String[] args) {
        int x = 0;

        if(x < 50 && x >= 0){
            System.out.println("Fail");
        } else if (x <= 60 && x >= 50) {
            System.out.println("Pass");
        } else if (x <= 70 && x > 60) {
            System.out.println("Merit");
        } else if (x <=100 && x > 70) {
            System.out.println("Distinction");
        } else {
            System.out.println("Invalid score");
        }
    }
}
