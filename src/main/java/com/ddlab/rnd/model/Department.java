package com.ddlab.rnd.model;

import lombok.Data;

@Data
public class Department {
    private long id;
    private String name;
    private String location;

    public Department(long id, String name, String location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }
}
