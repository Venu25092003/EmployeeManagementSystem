package com.proj.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.proj.model.User;
import com.proj.utils.Constants;
import com.proj.utils.DBconnection;

public class UserDao {
   public void saveuser(User user) {
	   try (
	    Connection connection = DBconnection.getConnection();
		PreparedStatement statement = connection.prepareStatement(Constants.Insert_user)) {
		statement.setString(1, user.getEmail());
		statement.setString(2,user.getPassword());
		statement.executeUpdate();
	   } catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	   }
   }
   public boolean ValidateUser(User user) {
	   try {
		Connection connection = DBconnection.getConnection();
		PreparedStatement statement = connection.prepareStatement(Constants.query2);
		statement.setString(1, user.getEmail());
		ResultSet result = statement.executeQuery();
		String email=null;
		String password=null;
		while(result.next()) {
			      email=result.getString(1);
			      password=result.getString(2);
			
		}
		return (user.getEmail().equals(email)&&user.getPassword().equals(password));
	   } catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	   }
	   return false;
   }
}
