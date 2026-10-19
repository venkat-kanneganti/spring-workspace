<%@ page import="com.spring.model.Employee" %>
<%@ page import="java.util.List" %><%--
  Created by IntelliJ IDEA.
  User: sivas
  Date: 10/15/2026
  Time: 6:31 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>Employee Details</h1>
<!-- addEmployee referring from employee controller where we returning jsp page-->
<a href="addEmployee">Add Employee</a>
<table width="100%" border="1">
<%
    List<Employee> employeeList = (List<Employee>) request.getAttribute("Emps");
    for(Employee employee: employeeList){
%>
        <tr>
            <td><%=employee.getId()%></td>
            <td><%=employee.getName()%></td>
            <td><%=employee.getAddress()%></td>
            <td><%=employee.getSalary()%></td>
            <td><a href="deleteEmployee?id=<%=employee.getId()%>">Delete</a></td>
        </tr>
<%
    }
%>
</table>
</body>
</html>
