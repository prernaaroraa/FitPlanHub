<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Trainer Profile</title>
</head>
<script src="/resources/js/main.js"></script>
<body>
<h2>Trainer Profile</h2>
<p><b>ID:</b> ${trainer.id}</p>
<p><b>Bio:</b> ${trainer.bio}</p>
<p><b>Experience:</b> ${trainer.experienceYears} years</p>

<form action="/follow/${trainer.id}/toggle" method="post">
  <button type="submit">
    <c:choose>
      <c:when test="${isFollowing}">Unfollow</c:when>
      <c:otherwise>Follow</c:otherwise>
    </c:choose>
  </button>
</form>

<h3>Plans</h3>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:forEach var="p" items="${plans}">
  <div>
    <b>${p.title}</b> ₹${p.price}
    <a href="/plans/${p.id}">View</a>
  </div>
</c:forEach>
</body>
</html>