package com.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.dataaccessobject.CommonDAO;
import com.model.Employee;
@WebServlet("/getemployee")
public class GetEmployee extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int empId = Integer.parseInt(request.getParameter("id"));
		CommonDAO dao = new CommonDAO();
		Employee employee = dao.getEmployee(empId);
		String employeeName = employee.getEmployeeName();
		double salary = employee.getSalary();
		int age = employee.getAge();
		String email = employee.getEmail();
		String phoneNumber = employee.getPhoneNumber();
		request.setAttribute("id", empId);
		request.setAttribute("name", employeeName);
		request.setAttribute("email", email);
		request.setAttribute("phone", phoneNumber);
		request.setAttribute("age", age);
		request.setAttribute("salary", salary);
		 RequestDispatcher requestDispatcher = request.getRequestDispatcher("update.jsp");
		 requestDispatcher.forward(request, response);
	}

}
