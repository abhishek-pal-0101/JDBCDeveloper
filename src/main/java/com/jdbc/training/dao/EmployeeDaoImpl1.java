package com.jdbc.training.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.training.entity.Employee1;

public class EmployeeDaoImpl1 implements EmployeeDao1{
	
	  private static final String INSERT_QUERY = "INSERT INTO EMPLOYEE VALUES (%d,'%s','%s',%d)";//format specifiers
	  
	  private static final String UPDATE_QUERY = "UPDATE EMPLOYEE SET NAME = '%s', GENDER = '%s', SALARY = '%d' WHERE ID = %d";
	  																	
	  private static Connection conn = null;
	  
	  static {
		  try {
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/student","root","AbhishekPAL844513@#");
		  } catch (SQLException e) {
			e.printStackTrace();
		  }
	  }

	@Override
	public void saveEmp(Employee1 e) throws SQLException {
		
		Statement statement = conn.createStatement();
		
		statement.executeUpdate(String.format(INSERT_QUERY, e.getId(),e.getName(),e.getGender(),e.getSalary()));
		
		statement.close();
		
		System.out.println("EmployeeDaoImpl1.saveEmp()");

	}

	@Override
	public void updateEmp(Employee1 e) {
		
		try(Statement statement = conn.createStatement()) {
		
			statement.executeUpdate(String.format(UPDATE_QUERY, e.getName(),e.getGender(),e.getSalary(),e.getId()));
			
		}catch(SQLException exception) {
			
			exception.printStackTrace();
		
		}
		
		System.out.println("EmployeeDaoImpl1.updateEmp()");
		
	}
	

	@Override
	public void deleteEmp(int id) {

	}

	@Override
	public void getAllEmp() {
		
	}

	
	
}
