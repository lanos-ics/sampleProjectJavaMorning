package com.example.sample.models;

public class Employee {
	
	private Long employeeId;
	private String employeeName; 
	private String designation; 
	private Long annualPackage;
	
	public Long getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public Long getAnnualPackage() {
		return annualPackage;
	}
	public void setAnnualPackage(Long annualPackage) {
		this.annualPackage = annualPackage;
	}
	
	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", designation=" + designation
				+ ", annualPackage=" + annualPackage + "]";
	} 
	
	
	

}
