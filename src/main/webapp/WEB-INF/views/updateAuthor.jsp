<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Update Author</title>
    <style>
        body { font-family: Arial; background: #f0f4f8; display: flex; justify-content: center; padding: 40px; }
        .form-card { background: white; padding: 30px; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.15); width: 400px; }
        h2 { color: #1F3864; }
        label { display: block; margin-top: 14px; font-weight: bold; color: #333; }
        input { width: 100%; padding: 8px; margin-top: 4px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }
        button { margin-top: 20px; width: 100%; padding: 10px; background: #2E5FA3; color: white; border: none; border-radius: 6px; cursor: pointer; font-size: 16px; }
    </style>
</head>
<body>
<div class='form-card'>
    <h2>Update Author</h2>
    <form action='/authors/update/${author.id}' method='post'>
        <label>Name:</label>
        <input type='text' name='name' value='${author.name}' required />
        <label>Nationality:</label>
        <input type='text' name='nationality' value='${author.nationality}' required />
        <label>Email:</label>
        <input type='email' name='email' value='${author.email}' required />
        <button type='submit'>Update Author</button>
    </form>
    <p><a href='/authors/list'>Back to list</a></p>
</div>
</body>
</html>
