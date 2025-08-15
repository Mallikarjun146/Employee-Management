<%@page import="com.model.Employee"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home Page</title>
</head>
<style>
table {
	margin: 0 auto;
}
</style>
<body style="text-align: center;">
	<h1>Welcome to Home Page</h1>
	<marquee> Welcome <b><%=session.getAttribute("name")%></b></marquee>
	<button style="text-align: right;; background-color: LavenderBlush;" ><a href="index.html" style="text-decoration: none;"">Logout</a></button>
	<br>
	<br>
	<table border="1">
	<button style ="background-color: yellow;"><a href="Employee.jsp" Style="text-decoration: none;">Add Employee</a></button>
	</br>
	</br>
		<tr>
			<th>Employee ID</th>
			<th>Employee Name</th>
			<th>Employee Age</th>
			<th>Employee Email</th>
			<th>Employee Phone Number</th>
			<th>Employee Salary</th>
			<th>Update Employee</th>
			<th>Delete Employee</th>
		</tr>
		<%
		List<Employee> empList = (List<Employee>) request.getAttribute("emplist");
		for (Employee emp : empList) {
		%>
		<tr>
			<td><%=emp.getEmployeeId()%></td>
			<td><%=emp.getEmployeeName()%></td>
			<td><%=emp.getAge()%></td>
			<td><%=emp.getEmail()%></td>
			<td><%=emp.getPhoneNumber()%></td>
			<td><%=emp.getSalary()%></td>
			<td><a href="getemployee?id=<%=emp.getEmployeeId()%>">Update Employee </a></td>
			<td><a href="delete?id=<%=emp.getEmployeeId()%>">Delete Employee </a></td>
		</tr>
		<%
		}
		%>
	</table>
</body>
</html>