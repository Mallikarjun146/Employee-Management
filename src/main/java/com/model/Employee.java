package com.model;

public class Employee {

	public Employee() {
		
	}
	private int employeeId;
	private String employeeName;
	private int age;
	private String email;
	private String phoneNumber;
	private double salary;
	public int getEmployeeId() {
		return employeeId;
	}
	public Employee(int employeeId, String employeeName, int age, String email, String phoneNumber, double salary) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.age = age;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.salary = salary;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public Employee(String employeeName, int age, String email, String phoneNumber, double salary) {
		super();
		this.employeeName = employeeName;
		this.age = age;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.salary = salary;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	

}
