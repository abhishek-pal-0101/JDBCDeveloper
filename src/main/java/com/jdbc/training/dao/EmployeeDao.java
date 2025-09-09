package com.jdbc.training.dao;

import java.util.List;

import com.jdbc.training.entity.Employee;

public interface EmployeeDao{

	public void saveEmployee(Employee e);
	
	public void updateEmployee(Employee e);
	
	public void deleteEmployeeById(int id);
	
	public Employee getEmployeeById(int id);
	
	public List<Employee> getAllEmployees();
	
	public void printAllEmployees();
	
}
