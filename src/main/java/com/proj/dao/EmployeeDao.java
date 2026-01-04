package com.proj.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.proj.model.Employee;
import com.proj.utils.Constants;
import com.proj.utils.DBconnection;

public class EmployeeDao {
	public ArrayList<Employee> getAllEmployees() {
		ArrayList<Employee> ans=null;
		try {
			Connection connection = DBconnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.get_employee);
			ResultSet resultSet = statement.executeQuery();
	        ans=new ArrayList<Employee>();
			while(resultSet.next()) {
				int empid = resultSet.getInt(1);
				String name=resultSet.getString(2);
				int age= resultSet.getInt(3);
				String email=resultSet.getString(4);
				String phone_num=resultSet.getString(5);
				double salary = resultSet.getDouble(6);
				Employee employee=new Employee(empid,name,age,email,phone_num,salary);
				ans.add(employee);
				
				
			}
		}
		catch(ClassNotFoundException |SQLException e) {
			e.printStackTrace();
		}
		return ans;
	}
	public void addEmployee(Employee employee) {
		try {
			Connection connection = DBconnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.add_employee);
			statement.setString(1,employee.getName());
			statement.setInt(2,employee.getAge());
			statement.setString(3,employee.getEmail());
			statement.setString(4, employee.getPhone_num());
			statement.setDouble(5, employee.getSalary());
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	public void DeleteEmployee(int id) {
		try {
			Connection connection = DBconnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.delete_employee);
			statement.setInt(1, id);
			statement.executeUpdate();
			
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	public void UpdateEmployee(int id) {
		try {
			Connection connection = DBconnection.getConnection();
			connection.prepareStatement(Constants.update_employee);
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
		
	}

}
