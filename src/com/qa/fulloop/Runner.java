package com.qa.fulloop;

import java.util.ArrayList;
import java.util.List;

public class Runner {

    public static void main(String[] args) {
        Animal animalOne = new Dog();
        Animal animalTwo = new Cat();
        Animal animalThree = new Hamster();




        System.out.println(animalOne.speak());
        System.out.println(animalTwo.speak());
        System.out.println(animalThree.speak());

        ArrayList<Animal> animals = new ArrayList<>();
        animals.add(animalOne);
        animals.add(animalTwo);
        animals.add(animalThree);

        for(Animal a : animals){
            System.out.println(a.speak());
        }

    }
}
