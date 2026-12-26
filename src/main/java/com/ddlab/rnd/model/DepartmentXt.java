package com.ddlab.rnd.model;

import lombok.Data;

@Data
public class DepartmentXt {
	private long id;
    private String name;
    private String location;
	private long projectId;
	private Project project;

	public DepartmentXt(long id, String name, String location, long projectId) {
		this.id = id;
		this.name = name;
		this.location = location;
		this.projectId = projectId;
	}
}