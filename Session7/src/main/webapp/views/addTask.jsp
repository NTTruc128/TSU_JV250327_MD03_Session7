
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add task</title>
</head>
<body>
<h2>Add Task</h2>
<form action="${pageContext.request.contextPath}/TaskController/addTask" method="post">
    <label for="taskName">Task Name: </label> <br/>
    <input type="text" id="taskName" name="taskName" /> <br />
    <label for="description">Description: </label> <br/>
    <input type="text" id="description" name="description" /> <br />
    <label>Status: </label> <br/>
    <input type="radio" id="statusDone" name="status" value="true" />
    <label for="statusDone">Done</label> <br />
    <input type="radio" id="statusNot" name="status" value="false" />
    <label for="statusNot">Yet</label> <br />

    <button type="submit">Add Task</button>

</form>
</body>
</html>
