package com.proj.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.proj.dao.EmployeeDao;

@WebServlet("/Delete")
public class DeleteServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int empid=Integer.parseInt(request.getParameter("id"));
		EmployeeDao empdao=new EmployeeDao();
		empdao.DeleteEmployee(empid);
		RequestDispatcher dispatcher = request.getRequestDispatcher("Employee");
		dispatcher.forward(request, response);
		
	}

}
