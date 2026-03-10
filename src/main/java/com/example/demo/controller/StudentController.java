package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;


@RestController
public class StudentController {
	
	StudentService service;

	public StudentController(StudentService service) {
		
		this.service = service;
	}
	
	@PostMapping("/create")
	public String create(@RequestBody Student st) {
		service.createStudent(st);
		return "Student is created";
	}
	
	@GetMapping("/get/{roll}")
	public Student get(@PathVariable int roll) {
		return service.getStudent(roll);
		
	}
	
	@GetMapping("/getall")
	public List<Student> getAll() {
		return service.getAllStudent();
	}
	
	@PutMapping("/update/{roll}")
	public void update(@PathVariable int roll, @RequestBody Student st ) {
		service.updateStudent(roll, st);
	}
	
	@DeleteMapping("/delete/{roll}")
	public void delete(@PathVariable int roll) {
		service.deleteStudent(roll);
	}
	
}
