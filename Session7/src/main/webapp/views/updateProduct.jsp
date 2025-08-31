<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h2>Cập nhật sản phẩm</h2>
<form action="<%=request.getContextPath()%>/ProductController/updateProduct" method="post">
    <input type="hidden" id="productId" name="productId" value="${product.productId}" />
    <label for="productName">Tên sản phẩm: </label> <br />
    <input type="text" id="productName" name="productName" value="${product.productName}" /> <br />
    <label for="description">Mô tả: </label> <br />
    <input type="text" id="description" name="description" value="${product.description}" /> <br />
    <label for="price">Giá: </label> <br />
    <input type="text" id="price" name="price" value="${product.price}" /> <br />
    <label for="categoryId">Danh mục: </label> <br />
    <select id="categoryId" name="categoryId">
        <option value="">Chọn danh mục</option>
        <c:forEach var="category" items="${categories}">
        <option value="${category.cateId}"
                <c:if test="${product.categoryId == category.cateId}">selected="selected"</c:if>>
                ${category.cateName}
        </option>
        </c:forEach>

        <input type="submit" value="Cập nhật">
        <a href="/ProductController/findAll" >Quay lại</a>
</form>
</body>
</html>
