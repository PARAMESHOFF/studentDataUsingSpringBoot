package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table
public class Employee {

	@Id
	private Integer empid;

	@Column
	private String name;

	@Column
	private Integer age;

	@Column
	private String dep;

	@Column
	private Double salary;

	public Employee() {
		super();
	}

	public Employee(Integer empid, String name, Integer age, String dep, Double salary) {
		super();
		this.empid = empid;
		this.name = name;
		this.age = age;
		this.dep = dep;
		this.salary = salary;
	}

	public Integer getEmpid() {
		return empid;
	}

	public void setEmpid(Integer empid) {
		this.empid = empid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getDep() {
		return dep;
	}

	public void setDep(String dep) {
		this.dep = dep;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}
}