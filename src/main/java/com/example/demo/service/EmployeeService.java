package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repo.EmployeeRepository;

@Service
public class EmployeeService {
	
	EmployeeRepository Repository;

	public EmployeeService(EmployeeRepository repository) {
		super();
		Repository = repository;
	}
	
	public void createEmp(Employee emp) {
		Repository.save(emp);
	}
	
	public Employee getEmp(Integer empid) {
		return Repository.findById(empid).orElse(null);
	}
	
	public List<Employee> getAllEmp() {
		return Repository.findAll();
	}

	public void updateEmp(Integer empid , Employee emp) {
		  Repository.save(emp);
	}
	
	public void deleteEmp(Integer empid) {
		Repository.deleteById(empid);
	}
}
