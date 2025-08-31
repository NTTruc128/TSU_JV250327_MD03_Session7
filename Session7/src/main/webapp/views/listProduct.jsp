<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h2>Danh sách sản phẩm</h2>
<a href="<%=request.getContextPath()%>/ProductController/initAddProduct" >Thêm mới sản phẩm</a>
<form action="/ProductController/findAll" method="get" >
    <select name="categoryId" id="categoryId">

<option value="">Select category</option>
        <c:forEach var="cate" items="${categories}">
            <option value="${cate.cateId}">${cate.cateName}</option>
        </c:forEach>
    </select>

        <input type="text" name="searchProductName" placeholder="Tìm kiếm sản phẩm" />
    <select name="sort" id="sort">
        <option value="ASC">Tăng dần</option>
        <option value="DESC">Giảm dần</option>
    </select>

    <input type="submit" value="Search">

</form>
<table border="1">
    <thead>
    <tr>
        <th>ID</th>
        <th>Tên sản phẩm</th>
        <th>Mô tả</th>
        <th>Giá</th>
        <th>Danh mục ID</th>
        <th>Thao tác</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="product" items="${products}">
    <tr>
        <td>${product.productId}</td>
        <td>${product.productName}</td>
        <td>${product.description}</td>
        <td>${product.price}</td>
        <td>${product.categoryId}</td>
        <td>
            <a href="<%=request.getContextPath()%>/ProductController/initUpdate?productId=${product.productId}">Sửa</a>
            <a href="<%=request.getContextPath()%>/ProductController/deleteProduct?productId=${product.productId}" onclick="return confirm('Bạn có thực sự muốn xoá?')">Xoá</a>
        </td>
    </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
