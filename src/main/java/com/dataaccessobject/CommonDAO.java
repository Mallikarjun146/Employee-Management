package com.dataaccessobject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.Utilities.Constants;
import com.Utilities.DBConnection;
import com.model.Employee;
import com.model.User;

public class CommonDAO {
	DBConnection connection = new DBConnection();

	public CommonDAO() {
		// TODO Auto-generated constructor stub
	}

	public void saveUser(User user) {
		try {
			Connection connection2 = connection.getConnection();
			PreparedStatement insertStatement = connection2.prepareStatement(Constants.queryString);
			insertStatement.setString(1, user.getUsername());
			insertStatement.setString(2, user.getPassword());
			insertStatement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}

	public boolean login(User user) throws ClassNotFoundException, SQLException {
		Connection connection2 = connection.getConnection();
		PreparedStatement insertStatement = connection2.prepareStatement(Constants.selectQuery);
		insertStatement.setString(1, user.getUsername());
		ResultSet resultSet = insertStatement.executeQuery();
		String username = null;
		String password = null;
		while (resultSet.next()) {
			username = resultSet.getString(1);
			password = resultSet.getString(2);
		}
		return (user.getUsername().equals(username) && user.getPassword().equals(password));

	}

	public List<Employee> getAllEmployees() {
		Connection connection2;
		List<Employee> allEmployees = new ArrayList<Employee>();
		try {
			connection2 = connection.getConnection();
			PreparedStatement insertStatement = connection2.prepareStatement(Constants.ALL_EMPLOYEES);
			ResultSet resultSet = insertStatement.executeQuery();
			while (resultSet.next()) {
				int empId = resultSet.getInt(1);
				String name = resultSet.getString(2);
				int age = resultSet.getInt(3);
				String email = resultSet.getString(4);
				String phoneNumber = resultSet.getString(5);
				double salary = resultSet.getDouble(6);
				Employee employee = new Employee(empId, name, age, email, phoneNumber, salary);
				allEmployees.add(employee);
			}

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return allEmployees;
	}

	public void addEmployee(Employee employee) {
		Connection connection2;
		try {
			connection2 = connection.getConnection();
			PreparedStatement insertStatement = connection2.prepareStatement(Constants.INSERT_EMPLOYEE);
			insertStatement.setString(1, employee.getEmployeeName());
			insertStatement.setInt(2, employee.getAge());
			insertStatement.setString(3, employee.getEmail());
			insertStatement.setString(4, employee.getPhoneNumber());
			insertStatement.setDouble(5, employee.getSalary());
			insertStatement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}

	public void deleteEmployee(int empId) {
		Connection connection2;
		try {
			connection2 = connection.getConnection();
			PreparedStatement insertStatement = connection2.prepareStatement(Constants.DELETE_EMPLOYEE);
			insertStatement.setInt(1, empId);
			insertStatement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}

	}

	public void updateEmployee(Employee employee) {
		Connection connection2;
		try {
			connection2 = connection.getConnection();
			PreparedStatement insertStatement = connection2.prepareStatement(Constants.UPDATE_EMPLOYEE);
			insertStatement.setString(1, employee.getEmployeeName());
			insertStatement.setInt(2, employee.getAge());
			insertStatement.setString(3, employee.getEmail());
			insertStatement.setString(4, employee.getPhoneNumber());
			insertStatement.setDouble(5, employee.getSalary());
			insertStatement.setInt(6, employee.getEmployeeId());
			insertStatement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}

	public Employee getEmployee(int empId) {
		Connection connection2;
		Employee emp = null;
		try {
			connection2 = connection.getConnection();
			PreparedStatement insertStatement = connection2.prepareStatement(Constants.GET_EMPLOYEE);
			insertStatement.setInt(1, empId);
			ResultSet resultSet = insertStatement.executeQuery();
			while (resultSet.next()) {

				String name = resultSet.getString(2);
				int age = resultSet.getInt(3);
				String email = resultSet.getString(4);
				String phoneNumber = resultSet.getString(5);
				double salary = resultSet.getDouble(6);
				emp = new Employee(empId, name, age, email, phoneNumber, salary);
			}
			return emp;

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return emp;
	}
}
