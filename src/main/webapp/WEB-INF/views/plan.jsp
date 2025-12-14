<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Plan Details</title>
</head>
<script src="/resources/js/main.js"></script>
<body>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:choose>
  <c:when test="${preview}">
    <h2>${plan.title}</h2>
    <p><b>Trainer ID:</b> ${plan.trainerId}</p>
    <p><b>Price:</b> ₹${plan.price}</p>
    <form action="/subscriptions/purchase/${plan.id}" method="post">
      <button type="submit">Subscribe</button>
    </form>
  </c:when>
  <c:otherwise>
    <h2>${plan.title}</h2>
    <p><b>Duration:</b> ${plan.durationDays} days</p>
    <article>${plan.description}</article>
  </c:otherwise>
</c:choose>
</body>
</html>