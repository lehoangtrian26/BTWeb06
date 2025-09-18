<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<title>Category Form</title>
</head>
<body>
	<h2>
		<c:choose>
			<c:when test="${not empty category}">Sửa Category</c:when>
			<c:otherwise>Thêm Category</c:otherwise>
		</c:choose>
	</h2>

	<form
		action="<c:url value='${empty category ? "/category/add" : "/category/edit"}'/>"
		method="post">
		<c:if test="${not empty category}">
			<input type="hidden" name="id" value="${category.id}" />
		</c:if>
		<label>Tên Category:</label> <input type="text" name="name"
			value="${category.name}" required /> <br>
		<br>
		<button type="submit">Lưu</button>
	</form>

	<br>
	<a
		href="<c:url value='/${sessionScope.user.roleId == 1 ? "user/home" : sessionScope.user.roleId == 2 ? "manager/home" : "admin/home"}'/>">
		Quay lại </a>
</body>
</html>
