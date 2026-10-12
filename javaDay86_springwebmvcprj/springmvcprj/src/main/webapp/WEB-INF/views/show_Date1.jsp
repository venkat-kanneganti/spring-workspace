<%@ page import="java.util.Map" %><%--
  Created by IntelliJ IDEA.
  User: sivas
  Date: 10/13/2026
  Time: 9:21 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>Data is getting through map</h1>
<!-- we need to fetch the data how we get request.get, creating one object and fetching data-->
<%
    Map<String, Object> getting_datafromcontroller = (Map<String, Object>) request.getAttribute("data");
%>
<b>Today Date: </b><%=getting_datafromcontroller.get("date")%><br/>
<b>My Name is: </b><%=getting_datafromcontroller.get("name")%><br/>
</body>
</html>
