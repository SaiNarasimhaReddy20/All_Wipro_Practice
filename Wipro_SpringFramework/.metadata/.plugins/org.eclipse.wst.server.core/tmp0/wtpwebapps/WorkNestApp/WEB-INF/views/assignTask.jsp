<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta charset="UTF-8">
    <title>Assign Task - WorkNest</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f4f9; margin: 0; padding: 0; }
        header { background: #007bff; color: white; padding: 15px; text-align: center; }
        .logout { float: right; margin-right: 20px; }
        .logout a { color: white; text-decoration: none; font-weight: bold; }
        .container { width: 80%; margin: 20px auto; background: white; padding: 20px; border-radius: 8px;
                     box-shadow: 0 0 8px rgba(0,0,0,0.1); }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { padding: 10px; border: 1px solid #ddd; text-align: left; }
        th { background: #007bff; color: white; }
        input[type=text], textarea, select, input[type=date] {
            width: 100%; padding: 8px; border-radius: 5px; border: 1px solid #ccc; margin-bottom: 10px;
        }
        button { padding: 8px 15px; border: none; border-radius: 5px; background: #28a745; color: white; cursor: pointer; }
        button:hover { background: #218838; }
        a.btn-back { display: inline-block; margin-bottom: 10px; text-decoration: none; color: #007bff; }
    </style>
</head>
<body>

<header>
    <h2>Assign Task</h2>
    <div class="logout">
        <a href="logout">Logout</a>
    </div>
</header>

<div class="container">
    <a href="adminDashboard.jsp" class="btn-back">← Back to Dashboard</a>

    <h3>Create and Assign New Task</h3>
    <form action="assignTask" method="post">
        <label>Task Title:</label>
        <input type="text" name="title" placeholder="Enter task title" required />

        <label>Description:</label>
        <textarea name="description" rows="4" placeholder="Enter task description" required></textarea>

        <label>Assign To:</label>
        <select name="assignedTo" required>
            <option value="">-- Select User --</option>
            <c:forEach var="user" items="${userList}">
                <option value="${user.id}">${user.name} (${user.username})</option>
            </c:forEach>
        </select>

        <label>Start Date:</label>
        <input type="date" name="startDate" required />

        <label>Due Date:</label>
        <input type="date" name="dueDate" required />

        <button type="submit">Assign Task</button>
    </form>
</div>

</body>
</html>