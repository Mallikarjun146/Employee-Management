<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Add Employee</title>
</head>
<body Style="text-align: center;">
<h1>Add New Employee</h1>
  <form action="addemployee" method="post">
     <input type = "hidden" name = "id">
    <div>
      <label for="name">Name : </label>
      <input type="text" id="name" name="name">
    </div>
    </br>
    <div>
      <label for="age">Age:</label>
      <input type="number" id="age" name="age">
    </div>
     </br>
    <div>
      <label for="email">Email:</label>
      <input type="email" id="email" name="email">
    </div>
     </br>
    <div>
      <label for="phone">Phone Number:</label>
      <input type="text" id="phone" name="phone">
    </div>
     </br>
    <div>
      <label for="salary">Salary</label>
      <input type="number" id="salary" name="salary">
    </div>
     </br>
    <div>
      <button type="submit">Submit</button>
       <button><a href="employees" style ="text-decoration: none;">Cancel</a></button>
    </div>
  </form>

</body>
</html>
```