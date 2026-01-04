package com.proj.utils;

public class Constants {
	public static final String url="jdbc:mysql://localhost:3306/webprojects";
	public static final String username="root";
	public static final String password="root";
	public static final String Insert_user="INSERT INTO USERS VALUES(?,?)";
	public static final String query2="select* from users where email=? ";
	public static final String get_employee="select*from employees";
    public static final String add_employee="insert into employees(name,age,email,phone_num,salary) values(?,?,?,?,?)";
    public static final String delete_employee="delete from employees where empid=?";
    public static final String update_employee="update employees set age=? where empid=?";
}
