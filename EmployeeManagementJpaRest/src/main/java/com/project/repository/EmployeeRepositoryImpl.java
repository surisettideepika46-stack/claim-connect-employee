package com.project.repository;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.project.model.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@Repository
@Transactional
public class EmployeeRepositoryImpl implements EmployeeRepository{
	
	
    @PersistenceContext
	EntityManager entityManager;
	@Override
	public String addEmployee(Employee employee) {
		entityManager.persist(employee);
		return "hey employee created successfully";
	}

	@Override
	public String upadateEmployee(Employee employee) {
	    entityManager.merge(employee);
		return "emplloyee updated successfully";
	}

	@Override
	public Employee getEmployee(int employeeId) {
		
		return entityManager.find(Employee.class, employeeId);
	}

	@Override
	public List<Employee> getAllEmployee() {
		TypedQuery<Employee> result = entityManager.createQuery("select e from Employee e ",Employee.class);
		return result.getResultList();
	}



	@Override
	public String deleteEmployee(int employeeId) {
		entityManager.remove(getEmployee(employeeId));
		return "employee removed successfully";
	}

	@Override
	public List<Employee> getAllEmployeeBetween(int intialSal, int finalSal) {
		
		TypedQuery<Employee> result = entityManager.createQuery("select e from Employee e where e.empSal between ? 1 and ?2",Employee.class);
		result.setParameter(1, intialSal);
		result.setParameter(2, finalSal);
		return result.getResultList();
	}

	@Override
	public List<Employee> getAllEmployeesByDesg(String empDesg) {
		TypedQuery<Employee> result = entityManager.createQuery("select e from Employee e where e.empDesg = ?1",Employee.class);
		result.setParameter(1, empDesg);
		return result.getResultList();
	}

}
