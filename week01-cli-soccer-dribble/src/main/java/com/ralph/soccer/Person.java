package com.ralph.soccer;

public abstract class Person {

    private final String name;

    Person(String name){
        this.name=name;
    }

    public String getName(){
        return name;
    }

    public abstract void introduce();
}
