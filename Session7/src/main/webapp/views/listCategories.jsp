<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>Danh sách danh mục</h1>
<a href="<%=request.getContextPath()%>/CategoryController/initAdd">Thêm mới danh mục</a>
<table border="1">
    <thead>
    <tr>
        <th>ID</th>
        <th>Tên danh mục</th>
        <th>Mô tả</th>
        <th>Trạng thái</th>
        <th>Hành động</th>
    </tr>
    </thead>

    <tbody>
    <c:forEach items="${categories}" var="category">
    <tr>
        <td>${category.cateId}</td>
        <td>${category.cateName}</td>
        <td>${category.description}</td>
        <td>${category.status?"Active":"Deactive"}</td>
        <td>
            <a href="<%=request.getContextPath()%>/CategoryController/initUpdate?cateId=${category.cateId}">Sửa</a>
            <a href="<%=request.getContextPath()%>/CategoryController/deleteCategory?cateId=${category.cateId}" onclick="return confirm('Bạn có thực sự muốn xoá?')">Xoá</a>
        </td>
    </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
