package com.example.Employee_EurekaServer.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.Employee_EurekaServer.Service.Emp_service;
import com.example.Employee_EurekaServer.model.Employee;

@RestController
@RequestMapping("/api/v1/employees")
public class Emp_Controller {

    @Autowired
    private Emp_service service;

    @PostMapping("/add")
    public Employee addEmployee(@RequestBody Employee emp) {
        return service.saveEmployee(emp);
    }

    @GetMapping("/all")
    public List<Employee> findAllEmployees() {
        return service.getEmployees();
    }

    @GetMapping("/find/{id}")
    public Employee findEmployeeById(@PathVariable int id) {
        return service.getEmployeeById(id);
    }

    @PutMapping("/update")
    public Employee updateEmployee(@RequestBody Employee emp) {
        return service.updateEmployee(emp);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return service.deleteEmployee(id);
    }
}