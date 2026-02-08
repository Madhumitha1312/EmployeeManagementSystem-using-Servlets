package com.codegnan.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.codegnan.dao.EmployeeDao;
import com.codegnan.model.Employee;


@WebServlet("/search")
public class SearchById extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		EmployeeDao dao = new EmployeeDao();
		try {
			Employee employee = dao.findById(id);
			if(employee != null) {
				request.setAttribute("employee", employee);
				RequestDispatcher rd = request.getRequestDispatcher("viewemp.jsp");
				rd.forward(request, response);	
			}
			else {
				request.setAttribute("status", "Invalid Id..");
				RequestDispatcher rd = request.getRequestDispatcher("viewbyid.jsp");
				rd.forward(request, response);	
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
