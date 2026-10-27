<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Game Report</title>
    <style type="text/css">
        body {
            font-family: Arial, Helvetica, sans-serif;
            background-color: #222;
            color: white;
            padding: 30px;
            display: flex;
            flex-direction: column;
            align-items: center;
        }

        h2 {
            color: #00ffff;
            text-decoration: underline;
        }

        table.report-table {
            width: 70%;
            border-collapse: collapse;
            background-color: #e0e0e0;
            color: #111;
            border: 4px solid #4a4a4a;
        }

        table.report-table th {
            background-color: #00ff00;
            color: #000;
            padding: 12px;
            font-size: 16px;
            border: 1px solid #333;
        }

        table.report-table td {
            padding: 10px;
            border: 1px solid #999;
            text-align: center;
            font-weight: bold;
        }

        .btn-back {
            margin-top: 20px;
            font-size: 16px;
            font-weight: bold;
            padding: 10px 20px;
            background-color: #00ff00;
            color: black;
            border: 2px solid #333;
            cursor: pointer;
            border-radius: 4px;
        }
    </style>
</head>
<body>

<h2>BlackJack Session History Report</h2>

<table class="report-table">
    <thead>
    <tr>
        <th>Game Number</th>
        <th>Player Total</th>
        <th>Dealer Total</th>
        <th>Game Result</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${sessions}" var="record">
        <tr>
            <td><c:out value="${record.gameNo}"/></td>
            <td><c:out value="${record.playerTotal}"/></td>
            <td><c:out value="${record.dealerTotal}"/></td>
            <td><c:out value="${record.gameResult}"/></td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<button type="button" class="btn-back" onclick="location.href='${pageContext.request.contextPath}/GameStart'">Back to Game</button>

</body>
</html>