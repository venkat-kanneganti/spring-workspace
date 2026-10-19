<%--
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
<h1>Add Employee</h1>
<form action="saveEmployee" method="post">
<table border="1">
    <tr>
        <td>Name:</td>
        <td><input name="name"/></td>
    </tr>
    <tr>
        <td>Address:</td>
        <td><input name="address"></td>
    </tr>
    <tr>
        <td>salary</td>
        <td><input type="number" name="salary"></td>
    </tr>
    <tr>
        <td>submit</td>
        <td colspan="2" align="center"><input type="submit" value="Save Employee"></td>
    </tr>
</table>
</form>
</body>
</html>
