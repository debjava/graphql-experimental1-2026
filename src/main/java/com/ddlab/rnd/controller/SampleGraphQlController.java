package com.ddlab.rnd.controller;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ddlab.rnd.model.Department;
import com.ddlab.rnd.model.DepartmentXt;
import com.ddlab.rnd.model.Developer;
import com.ddlab.rnd.model.Employee;
import com.ddlab.rnd.model.EmployeeXt;
import com.ddlab.rnd.model.Project;
import com.ddlab.rnd.model.SecurityOfficer;

@RestController
public class SampleGraphQlController {

	@QueryMapping
	public Developer getDeveloperById(@Argument("id") int id) {
		return new Developer(id, "John", "Abraham", 23, 1234);
	}

	@QueryMapping
	public SecurityOfficer getSecurityOfficeByName(@Argument("name") String name) {
		SecurityOfficer secOp = new SecurityOfficer(111, "LaxmiKanta", "Barik", 43, 500);
		secOp.setCity("Bangalore");
		secOp.setLocation("Karnataka");
		return secOp;
	}

	@QueryMapping
	public Employee getEmployeeById(@Argument("id") long id) {
		return new Employee(id, "Jane", "Doe", "jane.doe@example.com");
	}

	@QueryMapping
	public Department getDepartmentById(@Argument("id") long id) {
		return new Department(id, "Engineering", "Bangalore");
	}
	
	@QueryMapping
	public EmployeeXt getEmployeeById1(@Argument("id") long id) {
		return new EmployeeXt(id, "Jane", "Doe", "jane.doe@example.com",10l);
	}
	
	@QueryMapping
	public DepartmentXt getDepartmentById1(@Argument("id") long id) {
		return new DepartmentXt(id, "Engineering", "Bangalore", 2001l);
	}

	@QueryMapping
	public Project getProjectById(@Argument("projectId") long projectId) {
		return new Project(projectId, "GraphQL Platform", "GraphQL API modernization project");
	}

	@SchemaMapping(typeName = "EmployeeXt", field = "department")
	public DepartmentXt getDepartment(EmployeeXt employee) {
		long departmentId = employee.getDepartmentId();
		return new DepartmentXt(departmentId, "Engineering", "Bangalore", 2001L);
	}

	@SchemaMapping(typeName = "DepartmentXt", field = "project")
	public Project getProject(DepartmentXt department) {
		long projectId = department.getProjectId();
		return new Project(projectId, "GraphQL Platform", "GraphQL API modernization project");
	}

	@MutationMapping
	public Employee createEmployee(@Argument("id") long id, @Argument("firstName") String firstName,
			@Argument("lastName") String lastName, @Argument("email") String email) {
		System.out.println("Creating employee with ID: " + id + ", First Name: " + firstName + ", Last Name: "
				+ lastName + ", Email: " + email);
		return new Employee(id, firstName, lastName, email);
	}

	@MutationMapping
	public Department createDepartment(@Argument("id") long id, @Argument("name") String name,
			@Argument("location") String location) {
		System.out.println("Creating department with ID: " + id + ", Name: " + name + ", Location: " + location);
		return new Department(id, name, location);
	}

	@MutationMapping
	public Project createProject(@Argument("projectId") long projectId, @Argument("name") String name,
			@Argument("description") String description) {
		System.out.println(
				"Creating project with ID: " + projectId + ", Name: " + name + ", Description: " + description);
		return new Project(projectId, name, description);
	}
}