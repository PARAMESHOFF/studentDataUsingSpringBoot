package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repo.StudentRepositary;

@Service
public class StudentService {
	@Autowired
	StudentRepositary repositary;
	
	public Student getStudent(int roll, String name, int age, String gender, String email) {
		Student st = new Student(roll, name, age, gender, email );
		return repositary.save(st);
		
		
	}
}
