<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>BlackJack Game</title>
    <style type="text/css">
        * {
            box-sizing: border-box;
        }

        html, body {
            height: 100%;
            margin: 0;
            padding: 0;
            overflow: hidden;
            font-family: Arial, Helvetica, sans-serif;
            background-image: url("${pageContext.request.contextPath}/Images/BlackJack1.jpg");
            background-size: cover;
            background-repeat: no-repeat;
            background-position: center center;
        }

        .board-wrapper {
            position: absolute;
            top: 50%;
            left: 50%;
            transform: translate(-50%, -50%);
            width: 480px;
            text-align: center;
            z-index: 10;
        }

        .title {
            color: #0000cd;
            font-size: 32px;
            font-weight: 900;
            text-decoration: underline;
            margin: 0 0 12px 0;
            letter-spacing: 0.5px;
        }

        .action-row {
            margin-bottom: 12px;
        }

        .btn-top {
            font-size: 17px;
            font-weight: bold;
            padding: 7px 24px;
            border: 2px solid #333;
            cursor: pointer;
            box-shadow: 1px 1px 3px rgba(0,0,0,0.3);
        }

        .btn-top:disabled {
            cursor: not-allowed;
            opacity: 0.6;
        }

        .btn-hit {
            background-color: #00ffff;
            margin-right: 20px;
        }

        .btn-stand {
            background-color: #e9967a;
            margin-left: 20px;
        }

        table.game-table {
            margin: 0 auto;
            width: 340px;
            border: 7px solid #4a4a4a;
            background-color: #e0e0e0;
            border-collapse: collapse;
        }

        table.game-table th {
            background-color: #00ff00;
            color: #000;
            font-size: 18px;
            font-weight: bold;
            padding: 10px 6px;
            border: 1px solid #666;
            width: 50%;
        }

        table.game-table td {
            height: 40px;
            border: 1.5px solid #6fbf28;
            font-size: 16px;
            font-weight: bold;
            color: #111111;
            background-color: #e8e8e8;
            vertical-align: middle;
        }

        .scores-section {
            font-size: 18px;
            font-weight: bold;
            color: #000000;
            margin-top: 14px;
            line-height: 1.5;
        }

        .status-text {
            font-size: 15px;
            font-weight: bold;
            color: #111111;
            margin-top: 6px;
        }

        .bottom-buttons {
            margin-top: 15px;
            display: flex;
            justify-content: center;
            align-items: center;
            gap: 12px;
        }

        .bottom-btn {
            font-size: 15px;
            font-weight: bold;
            padding: 8px 14px;
            border: 2px solid #444;
            cursor: pointer;
            border-radius: 3px;
            box-shadow: 1px 1px 3px rgba(0,0,0,0.25);
        }

        .btn-salmon {
            background-color: #e9967a;
        }

        .btn-green {
            background-color: #00ff00;
        }
    </style>
</head>
<body>

<div class="board-wrapper">
    <h2 class="title">BlackJack Game</h2>

    <!-- Hit & Stand Controls -->
    <div class="action-row">
        <form action="${pageContext.request.contextPath}/playerHit" method="post" style="display:inline;">
            <button type="submit" class="btn-top btn-hit" <c:if test="${isGameOver}">disabled</c:if>>Hit</button>
        </form>
        <form action="${pageContext.request.contextPath}/DealerHit" method="post" style="display:inline;">
            <button type="submit" class="btn-top btn-stand" <c:if test="${isGameOver}">disabled</c:if>>Stand</button>
        </form>
    </div>

    <!-- 5-Row Scorecard Table (Direct Access, No Loops) -->
    <table class="game-table">
        <thead>
        <tr>
            <th>PlayerCards</th>
            <th>DealerCards</th>
        </tr>
        </thead>
        <tbody>
        <tr>
            <td><c:out value="${playerHand[0]}"/></td>
            <td><c:out value="${dealerHand[0]}"/></td>
        </tr>
        <tr>
            <td><c:out value="${playerHand[1]}"/></td>
            <td><c:out value="${dealerHand[1]}"/></td>
        </tr>
        <tr>
            <td><c:out value="${playerHand[2]}"/></td>
            <td><c:out value="${dealerHand[2]}"/></td>
        </tr>
        <tr>
            <td><c:out value="${playerHand[3]}"/></td>
            <td><c:out value="${dealerHand[3]}"/></td>
        </tr>
        <tr>
            <td><c:out value="${playerHand[4]}"/></td>
            <td><c:out value="${dealerHand[4]}"/></td>
        </tr>
        </tbody>
    </table>

    <!-- Scores and Status -->
    <div class="scores-section">
        <div>Player Score: <c:out value="${playerScore}"/></div>
        <div>Dealer Score: <c:out value="${dealerScore}"/></div>
        <div class="status-text">Game Status: <c:out value="${gameStatus}"/></div>
    </div>

    <!-- Bottom Action Buttons -->
    <div class="bottom-buttons">
        <button type="button" class="bottom-btn btn-salmon" onclick="location.href='${pageContext.request.contextPath}/GameReport'">
            View Session Report
        </button>

        <button type="button" class="bottom-btn btn-green" onclick="location.href='${pageContext.request.contextPath}/GameStart'">
            Play Again
        </button>

        <!-- Form POST ensures compatibility with @PostMapping("/GameSave") -->
        <form action="${pageContext.request.contextPath}/GameSave" method="post" style="display:inline; margin: 0;">
            <button type="submit" class="bottom-btn btn-salmon">
                Save
            </button>
        </form>
    </div>
</div>

</body>
</html>