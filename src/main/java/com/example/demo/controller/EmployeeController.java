package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

@RestController
public class EmployeeController {
	
	EmployeeService service;

	public EmployeeController(EmployeeService service) {
		super();
		this.service = service;
	}
	@PostMapping("/create")
	public String  create(@RequestBody Employee emp) {
		service.createEmp(emp);
		return "Employee is created";
	}
	@GetMapping("/get/{empid}")
	public Employee get(@PathVariable Integer empid) {
		return service.getEmp(empid);
		
	}
	
	@GetMapping("/getall")
	public List<Employee> getAll() {
		return service.getAllEmp();
	}
	@PutMapping("/update/{empid}")
	public String update(@PathVariable Integer empid, @RequestBody Employee emp) {
		service.updateEmp(empid, emp);
		return "Employee is Updated";
	}
	@DeleteMapping("/delete/{empid}")
	public String delete(@PathVariable Integer empid) {
		service.deleteEmp(empid);
		return "Employee is Deleted";
	}
}
