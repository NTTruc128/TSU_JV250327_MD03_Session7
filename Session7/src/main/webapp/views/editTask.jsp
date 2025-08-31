
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Update task</title>
</head>
<body>
<h2>Update Task</h2>
<form action="${pageContext.request.contextPath}/TaskController/updateTask" method="post">
    <input type="hidden" name="taskId" value="${task.taskId}" />
    <label for="taskName">Task Name: </label> <br/>
    <input type="text" id="taskName" name="taskName" value="${task.taskName}" /> <br />
    <label for="description">Description: </label> <br/>
    <input type="text" id="description" name="description" value="${task.description}" /> <br />
    <label>Status: </label> <br/>
    <input type="radio" id="statusDone" name="status" value="true" />
    <label for="statusDone">Done</label> <br />
    <input type="radio" id="statusNot" name="status" value="false" />
    <label for="statusNot">Yet</label> <br />

    <button type="submit">Update Task</button>

</form>
</body>
</html>
