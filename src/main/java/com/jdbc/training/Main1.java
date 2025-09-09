package com.jdbc.training;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.training.dao.EmployeeDao1;
import com.jdbc.training.dao.EmployeeDaoImpl1;
import com.jdbc.training.entity.Employee1;

public class Main1 {

	public static void main(String[] args) throws SQLException {
		
		EmployeeDao1 edao = new EmployeeDaoImpl1();
		// Interface			 // Class
		
		Employee1 manu = new Employee1(16,"Chintu","N/A",99777);
		
//		edao.saveEmp(shiv);
		
		edao.updateEmp(manu);
		
	}
}

// This is the approach 1