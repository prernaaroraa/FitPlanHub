<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Feed</title>
</head>
<script src="/resources/js/main.js"></script>
<body>
<h2>Personalized Feed</h2>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:forEach var="p" items="${plans}">
  <div class="card">
    <h3>${p.title}</h3>
    <p><b>Trainer:</b> ${p.trainerId}</p>
    <p><b>Price:</b> ₹${p.price}</p>
    <c:choose>
      <c:when test="${p.id in purchased}">
        <span>Purchased</span>
      </c:when>
      <c:otherwise>
        <a href="/plans/${p.id}">View</a>
      </c:otherwise>
    </c:choose>
  </div>
</c:forEach>
</body>
</html>