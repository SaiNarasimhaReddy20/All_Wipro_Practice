<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta charset="UTF-8">
    <title>Task Details - WorkNest</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f4f9; margin: 0; padding: 0; }
        header { background: #007bff; color: white; padding: 15px; text-align: center; }
        .logout { float: right; margin-right: 20px; }
        .logout a { color: white; text-decoration: none; font-weight: bold; }
        .container { width: 80%; margin: 20px auto; background: white; padding: 20px; border-radius: 8px;
                     box-shadow: 0 0 8px rgba(0,0,0,0.1); }
        .field-label { font-weight: bold; margin-top: 10px; }
        .btn-back { display: inline-block; margin-bottom: 10px; text-decoration: none; color: #007bff; }
        .btn-action { padding: 6px 12px; border: none; border-radius: 4px; cursor: pointer; color: white; margin-right: 5px; }
        .btn-complete { background: green; }
        .btn-comment { background: #ff9800; }
    </style>
</head>
<body>

<header>
    <h2>Task Details</h2>
    <div class="logout">
        <a href="logout">Logout</a>
    </div>
</header>

<div class="container">
    <a href="taskList.jsp" class="btn-back">← Back to Task List</a>

    <h3>Task: <c:out value="${task.title}" /></h3>

    <p class="field-label">Description:</p>
    <p><c:out value="${task.description}" /></p>

    <p class="field-label">Assigned To:</p>
    <p><c:out value="${task.assignedTo}" /></p>

    <p class="field-label">Start Date:</p>
    <p><c:out value="${task.startDate}" /></p>

    <p class="field-label">Due Date:</p>
    <p><c:out value="${task.dueDate}" /></p>

    <p class="field-label">Status:</p>
    <p><c:out value="${task.status}" /></p>

    <div style="margin-top: 20px;">
        <c:if test="${sessionScope.role == 'user'}">
            <form action="updateTaskStatus" method="post" style="display:inline;">
                <input type="hidden" name="taskId" value="${task.id}" />
                <button type="submit" class="btn-action btn-complete">Mark as Complete</button>
            </form>
            <form action="comments.jsp" method="get" style="display:inline;">
                <input type="hidden" name="taskId" value="${task.id}" />
                <button type="submit" class="btn-action btn-comment">Add/View Comments</button>
            </form>
        </c:if>
        <c:if test="${sessionScope.role == 'admin'}">
            <a href="editTask.jsp?taskId=${task.id}" class="btn-action btn-comment">Edit Task</a>
            <a href="deleteTask?taskId=${task.id}" class="btn-action btn-complete">Delete Task</a>
        </c:if>
    </div>
</div>

</body>
</html>