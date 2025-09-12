<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.contactmanager.model.Contact" %>
<html><head><title>Edit Contact</title></head><body>
<h2>Edit Contact</h2>
<% Contact c = (Contact) request.getAttribute("contact"); %>
<form method="post" action="ContactServlet">
<input type="hidden" name="action" value="edit"/>
<input type="hidden" name="id" value="<%=c.getId()%>"/>
Name: <input type="text" name="name" value="<%=c.getName()%>" required/><br/>
Email: <input type="email" name="email" value="<%=c.getEmail()%>" required/><br/>
Phone: <input type="text" name="phone" value="<%=c.getPhone()%>" required/><br/>
<input type="submit" value="Update Contact"/>
</form></body></html>