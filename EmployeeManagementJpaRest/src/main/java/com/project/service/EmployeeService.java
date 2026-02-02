package com.project.service;

import java.util.List;

import com.project.model.Employee;

public interface EmployeeService {
	
	public abstract String addEmployee(Employee employee);

	public abstract String upadateEmployee(Employee employee);

	public abstract Employee getEmployee(int employeeId);

	public abstract List<Employee> getAllEmployee();

	public abstract List<Employee> getAllEmployeeBetween(int intialSal , int finalSal);

	public abstract List<Employee> getAllEmployeesByDesg(String empDesg);
	
	public abstract String deleteEmployee(int employeeId);


}
