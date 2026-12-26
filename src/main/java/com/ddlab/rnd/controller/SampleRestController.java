package com.ddlab.rnd.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ddlab.rnd.model.DepartmentXt;
import com.ddlab.rnd.model.EmployeeXt;
import com.ddlab.rnd.model.Project;


@RestController
public class SampleRestController {
	
	@GetMapping("/employee/{id}")
	public EmployeeXt getEmployeeById(@PathVariable ("id") long id) {
		return new EmployeeXt(id, "Jane", "Doe", "jane.doe@example.com", 10l);
	}

	@GetMapping("/department/{id}")
	public DepartmentXt getDepartmentById(@PathVariable ("id") long id) {
		return new DepartmentXt(id, "Engineering", "Bangalore", 2001l);
	}

	@GetMapping("/project/{projectId}")
	public Project getProjectById(@PathVariable ("projectId") long projectId) {
		return new Project(projectId, "GraphQL Platform", "GraphQL API modernization project");
	}

}
