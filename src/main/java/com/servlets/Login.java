package com.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.Utilities.Constants;
import com.Utilities.DBConnection;
import com.dataaccessobject.CommonDAO;
import com.model.User;

@WebServlet("/login")
public class Login extends HttpServlet {   
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");	
		User user = new User(username,password);
		CommonDAO dao = new CommonDAO();
		try {
			boolean login = dao.login(user);
		  if(login) {
			  HttpSession session = request.getSession();
				String name = username.split("@")[0];
				session.setAttribute("name", name);
			  response.sendRedirect("employees");
		  }
		  else {
			  RequestDispatcher requestDispatcher = request.getRequestDispatcher("index.html");
			   requestDispatcher.forward(request, response);
		  }
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	}


