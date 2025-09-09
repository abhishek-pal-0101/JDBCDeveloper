package com.jdbc.training;

import java.sql.SQLException;

import com.jdbc.training.dao.EmployeeDao;
import com.jdbc.training.dao.EmployeeDaoImpl;
import com.jdbc.training.entity.Employee;

public class Main {
	
	public static void main(String[] args) {
		
		EmployeeDao dao = new EmployeeDaoImpl();
		
		Employee shiv = new Employee(13,858687,"Akshay Kumar","M");
		
//		dao.saveEmployee(shiv);
		dao.updateEmployee(shiv);//update wala code abhi adhura hai in the EmployeeDaoImpl.
		
		System.out.println("Main.main()");
		
	}
}
