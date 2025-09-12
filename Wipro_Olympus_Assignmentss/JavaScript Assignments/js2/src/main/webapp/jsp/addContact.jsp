<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html><head><title>Add Contact</title></head><body>
<h2>Add Contact</h2>
<form method="post" action="ContactServlet">
<input type="hidden" name="action" value="add"/>
Name: <input type="text" name="name" required/><br/>
Email: <input type="email" name="email" required/><br/>
Phone: <input type="text" name="phone" required/><br/>
<input type="submit" value="Add Contact"/>
</form></body></html>