<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta charset="UTF-8">
    <title>Task Comments - WorkNest</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f4f9; margin: 0; padding: 0; }
        header { background: #007bff; color: white; padding: 15px; text-align: center; }
        .logout { float: right; margin-right: 20px; }
        .logout a { color: white; text-decoration: none; font-weight: bold; }
        .container { width: 80%; margin: 20px auto; background: white; padding: 20px; border-radius: 8px;
                     box-shadow: 0 0 8px rgba(0,0,0,0.1); }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { padding: 10px; border: 1px solid #ddd; text-align: center; }
        th { background: #007bff; color: white; }
        textarea { width: 100%; padding: 10px; margin-top: 10px; border-radius: 5px; }
        button { margin-top: 10px; padding: 8px 15px; background: #28a745; color: white; border: none;
                 border-radius: 5px; cursor: pointer; }
        button:hover { background: #218838; }
        a.btn-back { display: inline-block; margin-bottom: 10px; text-decoration: none; color: #007bff; }
    </style>
</head>
<body>

<header>
    <h2>Task Comments</h2>
    <div class="logout">
        <a href="logout">Logout</a>
    </div>
</header>

<div class="container">
    <a href="taskList.jsp" class="btn-back">← Back to Task List</a>

    <h3>Comments for Task: <c:out value="${task.title}" /></h3>

    <!-- Comment List -->
    <c:if test="${empty commentList}">
        <p>No comments yet.</p>
    </c:if>
    <c:if test="${not empty commentList}">
        <table>
            <tr>
                <th>Commented By</th>
                <th>Comment</th>
                <th>Date</th>
            </tr>
            <c:forEach var="comment" items="${commentList}">
                <tr>
                    <td>${comment.user}</td>
                    <td>${comment.text}</td>
                    <td>${comment.date}</td>
                </tr>
            </c:forEach>
        </table>
    </c:if>

    <!-- Add New Comment -->
    <h4>Add a Comment</h4>
    <form action="addComment" method="post">
        <input type="hidden" name="taskId" value="${task.id}" />
        <textarea name="commentText" rows="4" placeholder="Write your comment here..." required></textarea>
        <br>
        <button type="submit">Submit Comment</button>
    </form>
</div>

</body>
</html>