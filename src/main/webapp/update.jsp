<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Employee</title>
</head>
<body Style="text-align: center;">
 <h1>Update Employee</h1>
  <form action="update" method="post">
  ID :  <input type="hidden" name =id value="<%= request.getAttribute("id")%>"><br><br>
  Name : <input type ="text" name ="name" value="<%= request.getAttribute("name") %>"> <br><br>
   Age : <input type ="text" name ="age" value="<%= request.getAttribute("age") %>">  <br><br>
    Email : <input type ="text" name ="email" value="<%= request.getAttribute("email")%>"> <br><br>
     Phone  : <input type ="text" name ="phone" value="<%= request.getAttribute("phone")%>">  <br><br>
      Salary : <input type ="text" name ="salary" value="<%= request.getAttribute("salary")%>"> <br><br>
      <button type="submit">Update</button>
  </form> 
</body>
</html>