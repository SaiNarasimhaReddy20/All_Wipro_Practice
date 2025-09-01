<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="styles.css">
</head>
<body>
    <h2>Welcome, Admin</h2>
    <p>Manage users and tasks effectively from this dashboard.</p>

    <nav>
        <ul>
            <li><a href="manageUsers.jsp">Manage Users</a></li>
            <li><a href="assignTask.jsp">Assign Task</a></li>
            <li><a href="taskList.jsp">View All Tasks</a></li>
            <li><a href="logout">Logout</a></li>
        </ul>
    </nav>

    <hr>

    <!-- Dashboard Summary -->
    <div>
        <h3>Quick Stats</h3>
        <p>Total Users: <c:out value="${totalUsers}" /></p>
        <p>Total Tasks: <c:out value="${totalTasks}" /></p>
        <p>Pending Tasks: <c:out value="${pendingTasks}" /></p>
        <p>Completed Tasks: <c:out value="${completedTasks}" /></p>
    </div>

    <hr>

    <!-- Recent Tasks -->
    <div>
        <h3>Recent Tasks</h3>
        <table border="1" cellpadding="8">
            <tr>
                <th>Task ID</th>
                <th>Title</th>
                <th>Assigned To</th>
                <th>Status</th>
            </tr>
            <c:forEach var="task" items="${recentTasks}">
                <tr>
                    <td>${task.id}</td>
                    <td>${task.title}</td>
                    <td>${task.assignedTo}</td>
                    <td>${task.status}</td>
                </tr>
            </c:forEach>
        </table>
    </div>
</body>
</html>