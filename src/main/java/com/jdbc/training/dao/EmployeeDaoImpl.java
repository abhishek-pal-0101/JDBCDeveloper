package com.jdbc.training.dao;
 
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import com.jdbc.training.entity.Employee;

public class EmployeeDaoImpl implements EmployeeDao{
	
	private static Connection conn;
	
	static {
		try {
			conn = 	DriverManager.getConnection("jdbc:mysql://localhost:3306/student","root","AbhishekPAL844513@#");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	
	@Override
	public void saveEmployee(Employee e) {
		try(Statement statement = conn.createStatement();) 
		{
			statement.executeUpdate("UPDATE EMPLOYEE VALUES("+e.getId()+",'"+e.getName()+"','"+e.getGender()+"',"+e.getSalary()+")");

			System.out.println("UPDATE EMPLOYEE VALUES("+e.getId()+",'"+e.getName()+"','"+e.getGender()+"',"+e.getSalary()+")");
			
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		
	}
	

	@Override
	public void updateEmployee(Employee e) {
		try(Statement statement = conn.createStatement();) 
		{
			statement.executeUpdate("INSERT INTO EMPLOYEE VALUES("+e.getId()+",'"+e.getName()+"','"+e.getGender()+"',"+e.getSalary()+")");

			System.out.println("INSERT INTO EMPLOYEE VALUES("+e.getId()+",'"+e.getName()+"','"+e.getGender()+"',"+e.getSalary()+")");
			
		} catch (SQLException e1) {
			e1.printStackTrace();
		}

	}

	@Override
	public void deleteEmployeeById(int id) {
	}

	@Override
	public Employee getEmployeeById(int id) {
		return null;
	}

	@Override
	public List<Employee> getAllEmployees() {
		return null;
	}

	@Override
	public void printAllEmployees() {	
		
	}

}
