<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Update Book</title>
    <style>
        body { font-family: Arial; background: #f0f4f8; display: flex; justify-content: center; padding: 40px; }
        .form-card { background: white; padding: 30px; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.15); width: 400px; }
        h2 { color: #1F3864; }
        label { display: block; margin-top: 14px; font-weight: bold; color: #333; }
        input, select { width: 100%; padding: 8px; margin-top: 4px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }
        button { margin-top: 20px; width: 100%; padding: 10px; background: #2E5FA3; color: white; border: none; border-radius: 6px; cursor: pointer; font-size: 16px; }
    </style>
</head>
<body>
<div class='form-card'>
    <h2>Update Book</h2>
    <form action='/books/update/${book.id}' method='post'>
        <label>Title:</label>
        <input type='text' name='title' value='${book.title}' required />
        <label>Genre:</label>
        <input type='text' name='genre' value='${book.genre}' required />
        <label>Price (Rs.):</label>
        <input type='number' step='0.01' name='price' value='${book.price}' required />
        <label>Publication Year:</label>
        <input type='number' name='publicationYear' value='${book.publicationYear}' required />
        <label>Author:</label>
        <select name='authorId'>
            <c:forEach var='a' items='${authors}'>
                <option value='${a.id}' ${a.id == book.author.id ? 'selected' : ''}>
                    ${a.name}
                </option>
            </c:forEach>
        </select>
        <button type='submit'>Update Book</button>
    </form>
    <p><a href='/books/list'>Back to list</a></p>
</div>
</body>
</html>
