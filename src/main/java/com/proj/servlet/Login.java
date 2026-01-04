package com.proj.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.proj.dao.UserDao;
import com.proj.model.User;
import com.proj.utils.Constants;
import com.proj.utils.DBconnection;

@WebServlet("/login")
public class Login extends HttpServlet {
       
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	     String email = request.getParameter("email");
	     String password = request.getParameter("password");
	     User user=new User(email,password);
	     UserDao userDao=new UserDao();
	     boolean isValid= userDao.ValidateUser(user);
	     if(isValid) {
	    	 HttpSession session = request.getSession();
	    	 session.setAttribute("email", user.getEmail());
	    	 RequestDispatcher dispatcher = request.getRequestDispatcher("Employee");
		     dispatcher.forward(request, response);
	    	 
	     }
	     else {
	    	 RequestDispatcher dispatcher = request.getRequestDispatcher("index.html");
		     dispatcher.forward(request, response);
	    	 
	     }
	     

   }
	


}
