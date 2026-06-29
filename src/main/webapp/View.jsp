<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.wipro.book.bean.BookBean" %>
<%
BookBean bookBean = (BookBean) request.getAttribute("bookBean");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Book</title>
</head>
<body>
<h2>Book Details</h2>
<table border="1">
<tr>
<th>Title</th>
<th>AuthorName</th>
</tr>
<tr>
<td><%= bookBean.getBooktitle() %></td>
<td><%= bookBean.getAuthor().getAuthorName() %></td>
</tr>
</table>
</body>
</html>