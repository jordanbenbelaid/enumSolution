package com.qa.enumprac;

public enum Status {

    NEW("Hi"), IN_PROGRESS("Hello"), COMPLETED("Hey");

    private String s;

    Status(String s){
        this.s = s;
    }

    public String getS(){
        return s;
    }
}
