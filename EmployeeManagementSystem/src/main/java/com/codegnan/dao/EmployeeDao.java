package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.model.Employee;

public class EmployeeDao {
	Connection con = null;
	
	public boolean saveEmployee(Employee employee) throws ClassNotFoundException, SQLException {
		con = ConnectionManager.getConnection(); 
		PreparedStatement ps = con.prepareStatement("insert into employee(name,email,password,age,gender,mobile,department,address) values(?,?,?,?,?,?,?,?)");
		ps.setString(1, employee.getName());
		ps.setString(2, employee.getEmail());
		ps.setString(3, employee.getPassword());
		ps.setInt(4, employee.getAge());
		ps.setString(5, employee.getGender());
		ps.setString(6, employee.getMobile());
		ps.setString(7, employee.getDepartment());
		ps.setString(8, employee.getAddress());
		
		int status = ps.executeUpdate();
		if(status != -1) {
			return true;
		}
	return false;
	}

	public void commit() {
		try {
			con.commit();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void rollback() {
		try {
			con.rollback();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public Employee login(String email, String password) throws ClassNotFoundException, SQLException {
		con = ConnectionManager.getConnection();
		PreparedStatement ps = con.prepareStatement("select * from employee where email=? and password=?");
		ps.setString(1, email);
		ps.setString(2, password);
		ResultSet rs = ps.executeQuery();
		Employee employee = new Employee();
		while(rs.next()) {
			employee.setId(rs.getInt(1));
			employee.setName(rs.getString(2));
			employee.setEmail(rs.getString(3));
			employee.setPassword(rs.getString(4));
			employee.setAge(rs.getInt(5));
			employee.setGender(rs.getString(6));
			employee.setMobile(rs.getString(7));
			employee.setDepartment(rs.getString(8));
			employee.setAddress(rs.getString(9));
			return employee;
		}
		return null;
	}

	public List<Employee> findAll() throws ClassNotFoundException, SQLException {
		con = ConnectionManager.getConnection();
		PreparedStatement ps = con.prepareStatement("select * from employee");
		ResultSet rs = ps.executeQuery();
		
		List<Employee> list = new ArrayList<Employee>();
		while(rs.next()) {
			Employee employee = new Employee();
			employee.setId(rs.getInt(1));
			employee.setName(rs.getString(2));
			employee.setEmail(rs.getString(3));
			employee.setPassword(rs.getString(4));
			employee.setAge(rs.getInt(5));
			employee.setGender(rs.getString(6));
			employee.setMobile(rs.getString(7));
			employee.setDepartment(rs.getString(8));
			employee.setAddress(rs.getString(9));
			
			list.add(employee);
		}
		
		return list;
	}

	public void deleteById(int id) throws ClassNotFoundException, SQLException {
		con = ConnectionManager.getConnection();
		PreparedStatement ps = con.prepareStatement("delete from employee where id = ?");
		ps.setInt(1, id);
		ps.executeUpdate();
		
	}

	public void updateEmployee(Employee employee) throws ClassNotFoundException, SQLException {
		con = ConnectionManager.getConnection();
		PreparedStatement ps = con.prepareStatement("update employee set name=?,email=?,password=?,age=?,gender=?,mobile=?,department=?,address=? where id=?");
		ps.setString(1, employee.getName());
		ps.setString(2, employee.getEmail());
		ps.setString(3, employee.getPassword());
		ps.setInt(4, employee.getAge());
		ps.setString(5, employee.getGender());
		ps.setString(6, employee.getMobile());
		ps.setString(7, employee.getDepartment());
		ps.setString(8, employee.getAddress());
		ps.setInt(9, employee.getId());
		
		ps.executeUpdate();
		
	}

	public Employee findById(int id) throws ClassNotFoundException, SQLException {
		con = ConnectionManager.getConnection();
		PreparedStatement ps = con.prepareStatement("select * from employee where id = ?");
		ps.setInt(1, id);
		ResultSet rs = ps.executeQuery();
		Employee employee = new Employee();
		while(rs.next()) {
			employee.setId(rs.getInt(1));
			employee.setName(rs.getString(2));
			employee.setEmail(rs.getString(3));
			employee.setPassword(rs.getString(4));
			employee.setAge(rs.getInt(5));
			employee.setGender(rs.getString(6));
			employee.setMobile(rs.getString(7));
			employee.setDepartment(rs.getString(8));
			employee.setAddress(rs.getString(9));
			return employee;
		}
		return null;
	}

	

}
