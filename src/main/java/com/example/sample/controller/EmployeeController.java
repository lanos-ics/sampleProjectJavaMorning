package com.example.sample.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sample.models.Employee;
import com.example.sample.service.EmployeeService;

@RestController
@RequestMapping("api/v1")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;
	
	// End-points : 
	
	@GetMapping("/employees")
	public ResponseEntity<List<Employee>> getEmployees()
	{
		List<Employee> employees = employeeService.getEmployees();
		
		return ResponseEntity.ok().body(employees);
		
	}
	@PostMapping("/employees")
	public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee)
	{
		Employee addedEmployee = employeeService.addEmployee(employee);
		return ResponseEntity.accepted().body(addedEmployee);
	}
	
	
	
	
}
