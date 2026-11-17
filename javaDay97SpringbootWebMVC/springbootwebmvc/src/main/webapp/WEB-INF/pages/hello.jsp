<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Insert Title Here</title>
</head>
<body>
<h1>Welcome to Spring Boot Web Application!!</h1>
<b>Good Morning: </b><%=request.getAttribute("accesingnametobrowser")%>
</body>
</html>