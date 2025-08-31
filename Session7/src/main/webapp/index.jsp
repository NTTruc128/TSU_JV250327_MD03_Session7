<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<a href="${pageContext.request.contextPath}/CategoryController/findAll">Bài tập 1,2</a><br />
<a href="${pageContext.request.contextPath}/ProductController/findAll">Bài tập 3,4,5</a> <br/>
<a href="${pageContext.request.contextPath}/TaskController/findAll">Bài tập 6</a>
</body>
</html>