package com.ddlab.rnd.model;

import lombok.Data;

@Data
public class Developer {
    private long id;
    private String firstName;
    private String lastName;
    private int age;
    private int salary;

    public Developer(long id, String firstName, String lastName, int age, int salary) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.salary = salary;
    }
}