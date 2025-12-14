<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Signup</title>
</head>
<script src="/resources/js/main.js"></script>
<body>
<h2>Create Account</h2>
<form action="/auth/signup" method="post">
  <input name="name" placeholder="Name" required/>
  <input name="email" type="email" placeholder="Email" required/>
  <input name="password" type="password" placeholder="Password" required/>
  <select name="role">
    <option value="USER">User</option>
    <option value="TRAINER">Trainer</option>
  </select>
  <button type="submit">Signup</button>
</form>
</body>
</html>