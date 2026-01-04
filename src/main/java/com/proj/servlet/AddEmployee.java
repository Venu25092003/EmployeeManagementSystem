package com.proj.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.proj.dao.EmployeeDao;
import com.proj.model.Employee;

@WebServlet("/addemployee")
public class AddEmployee extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("name");
		int age = Integer.parseInt(request.getParameter("age"));
	    String email=request.getParameter("email");
	    String phone=request.getParameter("phone_number");
	    Double salary=Double.parseDouble(request.getParameter("salary"));
	    Employee emp=new Employee(name,age,email,phone,salary);
	    EmployeeDao employee=new EmployeeDao();
	    employee.addEmployee(emp);
	    RequestDispatcher dispatcher = request.getRequestDispatcher("Employee");
	    dispatcher.forward(request, response);
	}
	
	

}
