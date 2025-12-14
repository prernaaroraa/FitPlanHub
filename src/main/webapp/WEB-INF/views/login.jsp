<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
</head>
<script src="/resources/js/main.js"></script>
<body>
<h2>Login</h2>
<form action="/auth/login" method="post">
  <input name="email" type="email" placeholder="Email" required/>
  <input name="password" type="password" placeholder="Password" required/>
  <button type="submit">Login</button>
</form>

<h3>Or login with OTP</h3>
<form action="/auth/send-otp" method="post">
  <input name="email" type="email" placeholder="Email" required/>
  <button type="submit">Send OTP</button>
</form>

<form action="/auth/verify-otp" method="post">
  <input name="email" type="email" placeholder="Email" required/>
  <input name="otp" type="text" placeholder="Enter OTP" required/>
  <button type="submit">Verify OTP</button>
</form>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:if test="${not empty error}">
  <p style="color:red">${error}</p>
</c:if>
</body>
</html>