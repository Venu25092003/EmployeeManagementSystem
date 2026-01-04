<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>sign up</title>
</head>
<body>
<h1>signup</h1>
<form action="signup" method="post" >
<label for="email">Email:</label>
<input type="email" name="email" placeholder="enter email" required></br></br>
<label for="password">Password:</label>
<input type="password" name="password" placeholder="enter password" required></br></br>
<label for="confirm_password">Password:</label>
<input type="text" name="confirm_password" placeholder="confirm password" required></br></br>
<input type="submit" value="signup">

</form>
<p>Are you Existing an User?<a href="index.html">Login</a><p>

</body>
</html>