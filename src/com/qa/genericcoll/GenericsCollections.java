package com.qa.genericcoll;

import java.util.HashMap;

public class GenericsCollections {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>();
        intBox.set(10);
        System.out.println(intBox.get());
        Box<String> stringBox = new Box<>();
        Box<Person> personBox = new Box<>();

        //hashmaps
        HashMap<Integer, String> names = new HashMap<>();
        names.put(1, "Jordan");
        names.put(2, "Sarah");
        names.put(3, "George");
        names.put(4, "Emma");

        System.out.println(names.get(1));

        System.out.println(names.size());

        for(HashMap.Entry<Integer, String> li : names.entrySet()){
            System.out.println(li.getKey() + ": " + li.getValue());
        }

        names.clear();
    }
}
