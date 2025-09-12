<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.contactmanager.model.Contact" %>
<html><head><title>Contact List</title></head><body>
<h2>Contact List</h2><a href="ContactServlet?action=add">Add New Contact</a>
<table border="1" cellpadding="5">
<tr><th>ID</th><th>Name</th><th>Email</th><th>Phone</th><th>Actions</th></tr>
<%
    List<Contact> contacts = (List<Contact>) request.getAttribute("contacts");
    if(contacts != null) for(Contact c : contacts) {
%>
<tr>
<td><%=c.getId()%></td><td><%=c.getName()%></td><td><%=c.getEmail()%></td><td><%=c.getPhone()%></td>
<td><a href="ContactServlet?action=edit&id=<%=c.getId()%>">Edit</a> | <a href="ContactServlet?action=delete&id=<%=c.getId()%>">Delete</a></td>
</tr>
<% } %>
</table></body></html>