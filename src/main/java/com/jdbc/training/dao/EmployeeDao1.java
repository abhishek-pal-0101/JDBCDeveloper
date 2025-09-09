package com.jdbc.training.dao;

import java.sql.SQLException;

import com.jdbc.training.entity.Employee1;

public interface EmployeeDao1 {

	public void saveEmp(Employee1 e) throws SQLException;
	
	public void updateEmp(Employee1 e);
	
	public void deleteEmp(int id);
	
	public void getAllEmp();
	
	
}
