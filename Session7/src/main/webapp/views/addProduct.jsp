<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h2>Thêm mới sản phẩm</h2>
<form action="<%=request.getContextPath()%>/ProductController/addProduct" method="post">
    <label for="productName">Tên sản phẩm: </label> <br />
    <input type="text" id="productName" name="productName" /> <br />
    <label for="description">Mô tả: </label> <br />
    <input type="text" id="description" name="description" /> <br />
    <label for="price">Giá: </label> <br />
    <input type="text" id="price" name="price" /> <br />
    <label for="categoryId">Danh mục: </label> <br />
    <select id="categoryId" name="categoryId">
        <option value="">Chọn danh mục</option>
        <c:forEach var="category" items="${categories}">
        <option value="${category.cateId}"
                <c:if test="${product.categoryId == category.cateId}">selected</c:if>>
                ${category.cateName}
        </option>
        </c:forEach>


        <input type="submit" value="Thêm">
    <a href="/ProductController/findAll" >Quay lại</a>
</form>
</body>
</html>
