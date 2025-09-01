<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Users - WorkNest</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f4f9; margin: 0; padding: 0; }
        header { background: #007bff; color: white; padding: 15px; text-align: center; }
        .logout { float: right; margin-right: 20px; }
        .logout a { color: white; text-decoration: none; font-weight: bold; }
        .container { width: 90%; margin: 20px auto; background: white; padding: 20px; border-radius: 8px;
                     box-shadow: 0 0 8px rgba(0,0,0,0.1); }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { padding: 10px; border: 1px solid #ddd; text-align: center; }
        th { background: #007bff; color: white; }
        input[type=text], input[type=password] {
            padding: 8px; width: 90%; border-radius: 4px; border: 1px solid #ccc;
        }
        button { padding: 6px 12px; border: none; border-radius: 4px; cursor: pointer; }
        .btn-add { background: #28a745; color: white; }
        .btn-edit { background: #f39c12; color: white; }
        .btn-delete { background: #e74c3c; color: white; }
    </style>
</head>
<body>

<header>
    <h2>Manage Users</h2>
    <div class="logout">
        <a href="logout">Logout</a>
    </div>
</header>

<div class="container">
    <h3>Add New User</h3>
    <form action="addUser" method="post">
        <table>
            <tr>
                <td><input type="text" name="name" placeholder="Full Name" required /></td>
                <td><input type="text" name="username" placeholder="Username" required /></td>
                <td><input type="password" name="password" placeholder="Password" required /></td>
                <td><button type="submit" class="btn-add">Add User</button></td>
            </tr>
        </table>
    </form>

    <h3>Existing Users</h3>
    <c:if test="${empty userList}">
        <p>No users found.</p>
    </c:if>
    <c:if test="${not empty userList}">
        <table>
            <tr>
                <th>User ID</th>
                <th>Full Name</th>
                <th>Username</th>
                <th>Actions</th>
            </tr>
            <c:forEach var="user" items="${userList}">
                <tr>
                    <td>${user.id}</td>
                    <td>${user.name}</td>
                    <td>${user.username}</td>
                    <td>
                        <a href="editUser.jsp?userId=${user.id}" class="btn btn-edit">Edit</a>
                        <a href="deleteUser?userId=${user.id}" class="btn btn-delete">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:if>
</div>

</body>
</html>