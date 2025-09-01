<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta charset="UTF-8">
    <title>User Dashboard - WorkNest</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
            background: #f5f5f5;
        }
        header {
            background: #007bff;
            color: white;
            padding: 15px;
            text-align: center;
        }
        nav {
            background: #333;
            padding: 10px;
            text-align: center;
        }
        nav a {
            color: white;
            margin: 0 15px;
            text-decoration: none;
        }
        nav a:hover {
            text-decoration: underline;
        }
        .container {
            width: 80%;
            margin: 20px auto;
            background: white;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 0 8px rgba(0,0,0,0.1);
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
        }
        th, td {
            padding: 10px;
            border: 1px solid #ddd;
            text-align: center;
        }
        th {
            background: #007bff;
            color: white;
        }
        .btn {
            padding: 6px 12px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            color: white;
        }
        .btn-complete {
            background: green;
        }
        .btn-comment {
            background: #ff9800;
        }
        .logout {
            float: right;
            margin-right: 20px;
            background: red;
            padding: 8px 12px;
            border-radius: 5px;
        }
        .logout a {
            color: white;
            text-decoration: none;
        }
    </style>
</head>
<body>

<header>
    <h2>Welcome, <c:out value="${sessionScope.username}" /></h2>
    <div class="logout">
        <a href="logout">Logout</a>
    </div>
</header>

<nav>
    <a href="userDashboard.jsp">Dashboard</a>
    <a href="taskList.jsp">My Tasks</a>
</nav>

<div class="container">
    <h3>My Assigned Tasks</h3>

    <c:if test="${empty taskList}">
        <p>No tasks assigned yet.</p>
    </c:if>

    <c:if test="${not empty taskList}">
        <table>
            <tr>
                <th>Task ID</th>
                <th>Task Title</th>
                <th>Description</th>
                <th>Start Date</th>
                <th>Due Date</th>
                <th>Status</th>
                <th>Actions</th>
            </tr>
            <c:forEach var="task" items="${taskList}">
                <tr>
                    <td><c:out value="${task.id}" /></td>
                    <td><c:out value="${task.title}" /></td>
                    <td><c:out value="${task.description}" /></td>
                    <td><c:out value="${task.startDate}" /></td>
                    <td><c:out value="${task.dueDate}" /></td>
                    <td><c:out value="${task.status}" /></td>
                    <td>
                        <form action="updateTaskStatus" method="post" style="display:inline;">
                            <input type="hidden" name="taskId" value="${task.id}">
                            <button type="submit" class="btn btn-complete">Mark Complete</button>
                        </form>
                        <form action="comments.jsp" method="get" style="display:inline;">
                            <input type="hidden" name="taskId" value="${task.id}">
                            <button type="submit" class="btn btn-comment">Add/View Comments</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:if>
</div>

</body>
</html>