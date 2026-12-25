package com.ddlab.rnd.model;

import lombok.Data;

@Data
public class Project {
    private long id;
    private String name;
    private String description;

    public Project(long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }
}
