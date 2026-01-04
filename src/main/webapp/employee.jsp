<%@ page import="java.util.*,com.proj.model.Employee" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>home page</title>
</head>
<body>
  <h4>welcome <%= session.getAttribute("email") %></h4>
  
  <h3> Add Employee:<a href="addemployee.jsp">addemployee</a></h3>
  <table border="1">
   <tr>
   <th>Employee Id</th>
   <th>Name</th>
   <th>Age</th>
   <th>Email</th>
   <th>Phone Number</th>
   <th>Salary</th>
   <th>Delete</th>
   <th>Update</th>
   <% ArrayList<Employee> emplist= (ArrayList<Employee>) request.getAttribute("empList");
   for(Employee emp:emplist){
	   
  
   %>   
    <tr>
		<td><%= emp.getEmpid() %></td>	
		<td><%= emp.getName()%></td>	
		<td><%= emp.getAge() %></td>	
		<td><%= emp.getEmail() %></td>	
		<td><%= emp.getPhone_num() %></td>	
		<td><%= emp.getSalary() %></td>	  
		<td><a href=Delete?id=<%=emp.getEmpid() %>>Delete emp</a></td>
		<td><a href=updateemp.jsp?id=<%=emp.getEmpid() %>>Update emp</a></td>
	
     
    
    </tr>
    <%} %>
   </tr>
   <tr>
   <td> </td>
   
   
   </tr>
  
  
  </table>

</body>
</html>