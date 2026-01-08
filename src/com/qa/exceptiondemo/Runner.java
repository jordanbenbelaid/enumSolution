package com.qa.exceptiondemo;

public class Runner {

    public static void main(String[] args) {

        try{
            System.out.println(divide(10, 0));
        } catch (InvalidDivisionException e){
            System.out.println("Custom Exception Error: cannot divide by 0");
            System.out.println(e.getMessage());
        } catch(ArithmeticException e){
            System.out.println(e.getMessage());
        } catch(Exception e){
            System.out.println(e.getMessage());
        } finally{
            System.out.println("This still runs");
            System.out.println("This runs again and again");
        }

    }

    static int divide(int a, int b) throws InvalidDivisionException{
        if(b == 0){
            throw new InvalidDivisionException("You cant divide by zero");
        } else{
            return a/b;
        }
    }

}
