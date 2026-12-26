package com.ddlab.rnd.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class SecurityOfficer extends Developer {
    private String city;
    private String location;
    public SecurityOfficer(long id, String firstName, String lastName, int age, int salary) {
        super(id, firstName, lastName, age, salary);
    }
}