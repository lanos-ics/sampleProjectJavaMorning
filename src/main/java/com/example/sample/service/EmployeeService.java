package com.example.sample.service;

import java.util.List;

import com.example.sample.models.Employee;

public interface EmployeeService {

	// i want to get all the employee : 
	
	public List<Employee> getEmployees();
	
	// i want to add 1 employee with all the details
	public Employee addEmployee(Employee employee);
	
	// i want to delete the employee based on the employeID : 
	public Employee deleteEmployee(Long employeeId);
	
	// i want to update the employee based on the employee id with the new Employee Details 
	public Employee updateEmployee(Long employeeId, Employee newEmployee);

	
}
