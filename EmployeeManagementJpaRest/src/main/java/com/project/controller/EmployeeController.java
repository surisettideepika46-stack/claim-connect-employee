package com.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.model.Employee;
import com.project.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	
	@Autowired
	EmployeeService employeeService;
	
	@GetMapping()
	public String sayHello() {
		return "hey hello from employee controller";
		
	}
	
	//above one is for example
	
	@PostMapping("/addemp")
	public String insertEmployee(@RequestBody Employee employee) {
		return employeeService.addEmployee(employee);
	}
	
	@PutMapping("/update/{eid}")
	public String updateEmployee(@PathVariable("eid") int employeeId , @RequestBody Employee employee) {
		return employeeService.upadateEmployee(employee);
	}
	
	@DeleteMapping("/deleteemp/{eid}")
	public String deleteEmployee(@PathVariable("eid")  int employeeId) {
		return employeeService.deleteEmployee(employeeId);
	}

	@GetMapping("/getemp/{eid}")
	public Employee getEmployee(@PathVariable("eid") int employeeId) {
		return employeeService.getEmployee(employeeId);
	}
	
	@GetMapping("/allemp")
	public List<Employee> getAllEmployee() {
		return employeeService.getAllEmployee();
	}

	
	@GetMapping("/allemp/{sal1}/{sal2}")
	public List<Employee> getAllEmployeeBySalary(@PathVariable("sal1") int sal1, @PathVariable ("sal2") int sal2) {
		return employeeService.getAllEmployeeBetween(sal1 , sal2);
	}

	@GetMapping("/allemp/bydesg/{empdesg}")
	public List<Employee> getALlEmployeeByDesg(@PathVariable("empdesg") String empdesg) {
		return employeeService.getAllEmployeesByDesg(empdesg);
	}

	@GetMapping("/test")
	public String test() {
	    Employee e = new Employee();
	    e.setEmpName("Test");
	    return e.getEmpName();
	}


}

