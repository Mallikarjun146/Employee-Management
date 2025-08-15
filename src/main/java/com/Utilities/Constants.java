package com.Utilities;

public class Constants {
	public static final String URL = "jdbc:mysql://localhost:3306/employeeManagement";
	public static final String USERNAME="root";
	public static final String PASSWORD="arjun146";
	public static final String queryString = "insert into users Values(?,?)";
	public static final String selectQuery = "select * from users where username =?";
	public static final String ALL_EMPLOYEES ="SELECT * FROM EMPLOYEES";
	public static final String INSERT_EMPLOYEE = "INSERT INTO EMPLOYEES(empNAME,AGE,EMAIL,PHONE_NUMBER,SALARY) VALUES(?,?,?,?,?)";
	public static final String DELETE_EMPLOYEE = "DELETE FROM EMPLOYEES WHERE EMPID=?";
	public static final String GET_EMPLOYEE = "SELECT * FROM EMPLOYEES WHERE EMPID=?";
	public static final String UPDATE_EMPLOYEE = "UPDATE EMPLOYEES SET empName=?, age=?, email=?, phone_number=?, salary=? WHERE EMPID =?";
}
