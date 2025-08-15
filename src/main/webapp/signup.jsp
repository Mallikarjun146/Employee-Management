<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Arjun Industries</title>
</head>
<body style="text-align: center; background-color:AliceBlue;">
<h2 >Welcome to Arjun Industries Employee Management Portal</h2>
<a href="#"><marquee><h4 style="color: red;">Click here to download the Quarter 2 Results</h4></marquee></a>
<form action="signup" method="post">
	<label for="email">Enter UserName</label>
	<input type="email" name="email" required 
		placeholder="Your email" /><br><br>
	<label for="password">Enter password </label>
	<input type="password" name="password" required
		placeholder="Your Password" /><br><br>
		<label for="confirm-password">Confirm password </label>
	<input type="password" name="confirm-password" required
		placeholder="confirm Password" /><br><br>
	<input type ="submit" value ="SignUp"><br><br>
	</form>
	<span>Are you existing User? <a href="index.html"><b>Login</b></a></span>
</body>
</html>