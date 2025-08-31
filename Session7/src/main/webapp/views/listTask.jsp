<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>List Task</title>
</head>
<body>
<h2>List Task</h2>

<a href="<%=request.getContextPath()%>/TaskController/initAdd" >Add a new Task</a>
<table border="1">
    <thead>
    <tr>
        <th>ID</th>
        <th>Task Name</th>
        <th>Description</th>
        <th>Status</th>
        <th>Action</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${tasks}" var="task">
        <tr>
            <td>${task.taskId}</td>
            <td>${task.taskName}</td>
            <td>${task.description}</td>
            <td>${task.status?"Done":"Yet"}</td>
            <td>
                <a href="<%=request.getContextPath()%>/TaskController/initUpdate?taskId=${task.taskId}" >Sửa</a>
                <a href="<%=request.getContextPath()%>/TaskController/deleteTask?taskId=${task.taskId}" onclick="return confirm('Bạn có chắc chắn muốn xoá?')" >Xoá</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</form>
</body>
</html>
