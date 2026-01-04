package com.proj.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.proj.dao.UserDao;
import com.proj.model.User;
import com.proj.utils.Constants;
import com.proj.utils.DBconnection;

@WebServlet("/signup")
public class signup extends HttpServlet {
	  protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {
	        request.getRequestDispatcher("signup.jsp").forward(request, response);
	    }

       
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	     String email = request.getParameter("email");
	     String password = request.getParameter("password");
	     String confpass = request.getParameter("confirm_password");
	     User user=new User(email,password);
	     UserDao userDao=new UserDao();
	     userDao.saveuser(user);
	     RequestDispatcher dispatcher = request.getRequestDispatcher("index.html");
	     dispatcher.forward(request, response);
	     

   }
	


}
