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
@WebServlet("/update")
public class UpdateEmployee extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		int age = Integer.parseInt(request.getParameter("age"));
		String gender = request.getParameter("gender");
		String mobile = request.getParameter("mobile");
		String department = request.getParameter("department");
		String address = request.getParameter("address");
		
		Employee emp = new Employee(id,name,email,password,age,gender,mobile,department,address);
		
		EmployeeDao dao = new EmployeeDao();
		try {
			dao.updateEmployee(emp);
			dao.commit();
			RequestDispatcher rd = request.getRequestDispatcher("findAll");
			rd.forward(request, response);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	

}
