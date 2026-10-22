<%@ page import="com.spring.model.Employee" %>
<%@ page import="java.util.List" %><%--
  Created by IntelliJ IDEA.
  User: sivas
  Date: 10/15/2026
  Time: 6:31 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<!--Calling from one jsp to other-->
<%@include file="header.jsp"%>
<!-- addEmployee referring from employee controller where we returning jsp page-->
<a href="addEmployee">Add Employee</a>
<p />
<table width="100%" border="1">
    <tr>
        <th align="right">Id</th>
        <th align="left">Name</th>
        <th align="left">Address</th>
        <th align="right">Salary</th>
        <th>Edit Action</th>
        <th>Delete Action</th>
    </tr>
<!-- replacing scriplets with jstl-->
    <%--"${Emps}" internally request.getattribute --%>
   <c:forEach items="${Emps}" var="emp">
       <tr>
           <td align="right"> <c:out value="${emp.id}"/> </td>
           <td align="left"> <c:out value="${emp.name}"/> </td>
           <td align="left"> <c:out value="${emp.address}"/> </td>
           <td align="right"> <c:out value="${emp.salary}"/> </td>
           <td align="center"> <a href="editEmployee?id=${emp.id}">Edit</a></td>
           <td align="center"> <a href="deleteEmployee?id=${emp.id}">Delete</a></td>
       </tr>
   </c:forEach>

</table>
</body>
</html>



<%-- Instead of using scriplets we use jstl tags as above
    <%
    List<Employee> employeeList = (List<Employee>) request.getAttribute("Emps");
    for(Employee employee: employeeList){
    %>
        <tr>
            <td align="right"><%=employee.getId()%></td>
            <td align="left"><%=employee.getName()%></td>
            <td align="left"><%=employee.getAddress()%></td>
            <td align="right"><%=employee.getSalary()%></td>
            <td align="center"><a href="editEmployee?id=<%=employee.getId()%>">Edit</a></td>
            <td align="center"><a href="deleteEmployee?id=<%=employee.getId()%>">Delete</a></td>
        </tr>
    <%
    }
    %>
    --%>
