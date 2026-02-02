package com.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.model.Employee;
import com.project.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	@Autowired
	EmployeeRepository employeeRepository;
	
	@Override
	public String addEmployee(Employee employee) {
		
		return employeeRepository.addEmployee(employee);
	}

	@Override
	public String upadateEmployee(Employee employee) {
		
		return employeeRepository.upadateEmployee(employee);
	}

	@Override
	public Employee getEmployee(int employeeId) {
		
		return employeeRepository.getEmployee(employeeId);
	}

	@Override
	public List<Employee> getAllEmployee() {
		
		return employeeRepository.getAllEmployee();
	}

	@Override
	public List<Employee> getAllEmployeeBetween(int intialSal, int finalSal) {
		
		return employeeRepository.getAllEmployeeBetween(intialSal, finalSal);
	}

	@Override
	public List<Employee> getAllEmployeesByDesg(String empDesg) {
		
		return employeeRepository.getAllEmployeesByDesg(empDesg);
	}

	@Override
	public String deleteEmployee(int employeeId) {
		
		return employeeRepository.deleteEmployee(employeeId);
	}

	

}
