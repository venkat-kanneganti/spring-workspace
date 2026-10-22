<%@ page import="com.spring.model.Employee" %><%--
  Created by IntelliJ IDEA.
  User: sivas
  Date: 10/21/2026
  Time: 9:53 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<!-- change this to jstl (home work)-->
<%
    Employee emp = (Employee) request.getAttribute("emp");
%>
<h1>Update Employee</h1>
<form action="updateEmployee" method="post">
    <input type="hidden" name="id" value="<%=emp.getId()%>">
    <table border="1">
        <tr>
            <td>Name:</td>
            <td><input name="name" value="<%=emp.getName()%>"/></td>
        </tr>
        <tr>
            <td>Address:</td>
            <td><input name="address" value="<%=emp.getAddress()%>"></td>
        </tr>
        <tr>
            <td>salary</td>
            <td><input type="number" name="salary" value="<%=emp.getSalary()%>"></td>
        </tr>
        <tr>
            <td>submit</td>
            <td colspan="2" align="center"><input type="submit" value="Update Employee"></td>
        </tr>
    </table>
</form>
</body>
</html>
