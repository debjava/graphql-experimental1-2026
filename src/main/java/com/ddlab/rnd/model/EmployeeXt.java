package com.ddlab.rnd.model;

import lombok.Data;

@Data
public class EmployeeXt {
	private long id;
    private String firstName;
    private String lastName;
    private String email;
	private long departmentId;
	private DepartmentXt department;

	public EmployeeXt(long id, String firstName, String lastName, String email, long departmentId) {
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.departmentId = departmentId;
	}
}