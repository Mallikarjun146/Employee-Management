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
import java.sql.SQLException;
import com.Utilities.Constants;
import com.Utilities.DBConnection;
import com.dataaccessobject.CommonDAO;
import com.model.User;

@WebServlet("/signup")
public class SignUp extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("email");
		String password = request.getParameter("password");
		HttpSession session = request.getSession();
		User user = new User(username, password);
		CommonDAO commondao = new CommonDAO();
		commondao.saveUser(user);
		 RequestDispatcher requestDispatcher = request.getRequestDispatcher("index.html");
		   requestDispatcher.forward(request, response);
}
}
