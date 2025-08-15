package com.servlets;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.dataaccessobject.CommonDAO;
import com.model.Employee;

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doPost(req, resp);
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		CommonDAO commonDao = new CommonDAO();
		
		List<Employee> allEmployees = commonDao.getAllEmployees();
		request.setAttribute("emplist", allEmployees);
		
	   RequestDispatcher requestDispatcher = request.getRequestDispatcher("home.jsp");
	   requestDispatcher.forward(request, response);
	}

}
