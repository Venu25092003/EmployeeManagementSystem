package com.proj.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;

import com.proj.dao.EmployeeDao;
import com.proj.model.Employee;

@WebServlet("/Employee")
public class Employeeservlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
		
			
	}
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	EmployeeDao employeeDao=new EmployeeDao();
	ArrayList<Employee> allEmployees = employeeDao.getAllEmployees();
	request.setAttribute("empList", allEmployees);
	RequestDispatcher dispatcher = request.getRequestDispatcher("employee.jsp");
	dispatcher.forward(request, response);
	
		
		
}

}
