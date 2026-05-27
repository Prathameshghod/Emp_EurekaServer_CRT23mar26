package com.example.Employee_EurekaServer.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Employee_EurekaServer.model.Employee;
import com.example.Employee_EurekaServer.Repository.Emp_Repository;

import java.util.List;
@Service
public class Emp_service {
	@Autowired
	private Emp_Repository repo;
	
	public Employee saveEmployee(Employee emp) {
		return repo.save(emp);
	}
	public List<Employee> getEmployees() {
		return repo.findAll();
	}
	public Employee getEmployeeById(int id) {
		return repo.findById(id).orElse(null);
	}
	public String deleteEmployee(int id) {
			repo.deleteById(id);
			return "Employee deleted !" + id;
	}
	public Employee updateEmployee(Employee emp) {
		return repo.save(emp);
	}
}
