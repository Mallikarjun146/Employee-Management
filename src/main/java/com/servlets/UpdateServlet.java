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

/**
 * Servlet implementation class UpdateServlet
 */
@WebServlet("/update")
public class UpdateServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		String name =request.getParameter("name");
		String email  =request.getParameter("email");
		String phone =request.getParameter("phone");
		int age =Integer.parseInt( request.getParameter("age"));
		double salary =Double.parseDouble( request.getParameter("salary"));
		Employee emp = new Employee(id,name,age,email,phone,salary);
		CommonDAO dao = new CommonDAO();
		dao.updateEmployee(emp);
		response.sendRedirect("employees");
	}

}
