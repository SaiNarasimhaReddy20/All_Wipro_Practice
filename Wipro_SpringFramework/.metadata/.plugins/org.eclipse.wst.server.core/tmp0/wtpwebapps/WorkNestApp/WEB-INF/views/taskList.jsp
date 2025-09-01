<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta charset="UTF-8">
    <title>Task List - WorkNest</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f4f9;
            margin: 0;
            padding: 0;
        }
        header {
            background: #007bff;
            color: white;
            padding: 15px;
            text-align: center;
        }
        .logout {
            float: right;
            margin-right: 20px;
        }
        .logout a { color: white; text-decoration: none; font-weight: bold; }
        .container {
            width: 90%;
            margin: 20px auto;
            background: white;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 0 8px rgba(0,0,0,0.1);
        }
        table {
            width: 100%;
            border-collapse: collapse;
        }
        th, td {
            padding: 10px;
            border: 1px solid #ddd;
            text-align: center;
        }
        th { background: #007bff; color: white; }
        .btn {
            padding: 5px 10px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            color: white;
        }
        .btn-view { background: #3498db; }
        .btn-edit { background: #f39c12; }
        .btn-delete { background: #e74c3c; }
    </style>
</head>
<body>

<header>
    <h2>Task List</h2>
    <div class="logout">
        <a href="logout">Logout</a>
    </div>
</header>

<div class="container">
    <c:if test="${empty taskList}">
        <p>No tasks available.</p>
    </c:if>

    <c:if test="${not empty taskList}">
        <table>
            <tr>
                <th>ID</th>
                <th>Title</th>
                <th>Description</th>
                <th>Assigned To</th>
                <th>Status</th>
                <th>Start Date</th>
                <th>Due Date</th>
                <th>Actions</th>
            </tr>
            <c:forEach var="task" items="${taskList}">
                <tr>
                    <td>${task.id}</td>
                    <td>${task.title}</td>
                    <td>${task.description}</td>
                    <td>${task.assignedTo}</td>
                    <td>${task.status}</td>
                    <td>${task.startDate}</td>
                    <td>${task.dueDate}</td>
                    <td>
                        <a href="taskDetails.jsp?taskId=${task.id}" class="btn btn-view">View</a>
                        <c:if test="${sessionScope.role == 'admin'}">
                            <a href="editTask.jsp?taskId=${task.id}" class="btn btn-edit">Edit</a>
                            <a href="deleteTask?taskId=${task.id}" class="btn btn-delete">Delete</a>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:if>
</div>

</body>
</html>