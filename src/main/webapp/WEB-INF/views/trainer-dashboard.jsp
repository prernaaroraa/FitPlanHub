<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Trainer Dashboard</title>
</head>
<script src="/resources/js/main.js"></script>
<body>
<h2>Your Plans</h2>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:forEach var="p" items="${plans}">
  <div>
    <b>${p.title}</b> ₹${p.price}
    <form action="/plans/${p.id}/delete" method="post" style="display:inline;">
      <button type="submit">Delete</button>
    </form>
    <form action="/plans/${p.id}/update" method="post">
      <input name="title" value="${p.title}"/>
      <input name="price" value="${p.price}"/>
      <input name="durationDays" value="${p.durationDays}"/>
      <textarea name="description">${p.description}</textarea>
      <button type="submit">Save</button>
    </form>
  </div>
</c:forEach>

<h3>Create New Plan</h3>
<form action="/plans" method="post">
  <input name="title" placeholder="Title" required/>
  <textarea name="description" placeholder="Description" required></textarea>
  <input name="price" type="number" step="0.01" placeholder="Price" required/>
  <input name="durationDays" type="number" placeholder="Duration (days)" required/>
  <button type="submit">Create</button>
</form>
</body>
</html>