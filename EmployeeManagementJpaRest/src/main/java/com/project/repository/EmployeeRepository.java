package com.project.repository;

import java.util.List;

import com.project.model.Employee;

public interface EmployeeRepository {

	public abstract String addEmployee(Employee employee);

	public abstract String upadateEmployee(Employee employee);
	
	public abstract String deleteEmployee(int employeeId);

	public abstract Employee getEmployee(int employeeId);

	public abstract List<Employee> getAllEmployee();

	public abstract List<Employee> getAllEmployeeBetween(int intialSal , int finalSal);

	public abstract List<Employee> getAllEmployeesByDesg(String empDesg);

}
