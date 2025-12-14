<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitPlanHub – Explore Plans</title>
<link rel="stylesheet" href="/resources/css/style.css"/>
<script src="/resources/js/main.js"></script>
</head>
<script src="/resources/js/main.js"></script>
<body>
<nav>
  <a href="/plans">Plans</a>
  <a href="/feed">Feed</a>
  <a href="/trainer-dashboard">Dashboard</a>
  <a href="/auth/login">Login</a>
</nav>

<h1>All Fitness Plans</h1>
<c:forEach var="p" items="${plans}">
  <div class="card">
    <h3>${p.title}</h3>
    <p><b>Trainer ID:</b> ${p.trainerId}</p>
    <p><b>Price:</b> ₹${p.price}</p>
    <a href="/plans/${p.id}"><button>View</button></a>
  </div>
</c:forEach>
</body>
</html>