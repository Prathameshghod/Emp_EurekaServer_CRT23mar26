package com.example.Employee_EurekaServer.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Employee_EurekaServer.model.Employee;

public interface Emp_Repository extends JpaRepository<Employee,Integer>{

}
