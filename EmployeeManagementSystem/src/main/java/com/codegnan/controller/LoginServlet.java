package com.codegnan.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.codegnan.dao.EmployeeDao;
import com.codegnan.model.Employee;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email = request.getParameter("email");	
		String password = request.getParameter("password");
		HttpSession session = request.getSession(true);
		if(email.equals("admin@codegnan.com") && password.equals("admin@cg")) {
			session.setAttribute("email", email);
			RequestDispatcher rd = request.getRequestDispatcher("admin.jsp");
			rd.forward(request, response);
		}
		else {
			EmployeeDao dao = new EmployeeDao();
			try {
				Employee employee = dao.login(email, password);
				if(employee != null ) {
					request.setAttribute("employee", employee);
					RequestDispatcher rd = request.getRequestDispatcher("userprofile.jsp");
					rd.forward(request, response);
				}
				else{
					request.setAttribute("status", "Invalid Credentials");
					RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
					rd.forward(request, response);
				}
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
}
