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


@WebServlet("/addemployee")
public class AddEmployee extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name  = request.getParameter("name");
		int age =  Integer.parseInt(request.getParameter("age"));
		String email =request.getParameter("email");
		String phoneNumber = request.getParameter("phone");
		double salary = Double.parseDouble(request.getParameter("salary"));
	    Employee employee = new Employee(name, age,email,phoneNumber,salary);
	    CommonDAO commonDao=new CommonDAO();
	    commonDao.addEmployee(employee);
	   response.sendRedirect("employees");
	}

}
