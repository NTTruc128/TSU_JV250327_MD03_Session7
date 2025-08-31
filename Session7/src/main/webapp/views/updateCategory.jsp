

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>Thêm mới danh mục</h1>
<form method="post" action="<%=request.getContextPath()%>/CategoryController/updateCategory">
    <input type="hidden" name="cateId" value="${category.cateId}" />
    <label for="cateName">Tên danh mục:</label><br/>
    <input type="text" id="cateName" name="cateName" value="${category.cateName}" /> <br/>

    <label for="description">Mô tả:</label><br/>
    <input type="text" id="description" name="description" value="${category.description}"/><br/>

    <div style="display: flex; gap: 20px; margin: 10px">
        <label>Trạng thái:</label>
        <input type="radio" name="status" value="true"  /> Có
        <input type="radio" name="status" value="false" /> Không
    </div>

    <input type="submit" value="Cập nhật" /> <br />
    <a href="/CategoryController/findAll">Quay lại</a>
</form>

</body>
</html>
