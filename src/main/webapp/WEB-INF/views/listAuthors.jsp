<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Author List</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f0f4f8; margin: 0; padding: 20px; }
        h2 { text-align: center; color: #1F3864; }
        table { width: 90%; margin: 20px auto; border-collapse: collapse; background: white; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        th { background: #1B5E20; color: white; padding: 12px; text-align: left; }
        td { padding: 10px 12px; border-bottom: 1px solid #ddd; }
        tr:hover { background: #f1f8f1; }
        .btn { background: #2E5FA3; color: white; padding: 5px 12px; border-radius: 4px; text-decoration: none; }
        .btn-add { display: block; width: 160px; margin: 20px auto; padding: 10px; background: #1B5E20; color: white; text-align: center; border-radius: 6px; text-decoration: none; }
        .msg-success { color: green; text-align: center; font-weight: bold; }
        .msg-error   { color: red;   text-align: center; font-weight: bold; }
    </style>
</head>
<body>
    <h2>Authors</h2>
    <c:if test='${not empty success}'><p class='msg-success'>${success}</p></c:if>
    <c:if test='${not empty error}'><p class='msg-error'>${error}</p></c:if>
    <table>
        <tr><th>ID</th><th>Name</th><th>Nationality</th><th>Email</th><th>Action</th></tr>
        <c:forEach var='author' items='${authors}'>
        <tr>
            <td>${author.id}</td>
            <td>${author.name}</td>
            <td>${author.nationality}</td>
            <td>${author.email}</td>
            <td><a class='btn' href='/authors/edit/${author.id}'>Edit</a></td>
        </tr>
        </c:forEach>
    </table>
    <a class='btn-add' href='/authors/add'>+ Add New Author</a>
    <p style='text-align:center'><a href='/books/list'>Manage Books</a></p>
</body>
</html>
