package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repo.StudentRepository;

@Service
public class StudentService {
	
	StudentRepository repository;

	
	
	public StudentService(StudentRepository repository) {
		
		this.repository = repository;
	}

	public void createStudent(Student st) {
		repository.save(st);

	}
	
	public Student getStudent(int roll) {
		  return repository.findById(roll).orElse(null);
	}
	
	public List<Student> getAllStudent() {
		 return repository.findAll();
	}
	
	public void updateStudent(int roll, Student st) {
		repository.save(st);
	}
	
	public void deleteStudent(int roll) {
		repository.deleteById(roll);
	}
	
}
