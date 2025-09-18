<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<h2>Danh sách Category</h2>
<form method="get" action="category">
	<input type="hidden" name="action" value="search" /> <input type="text"
		name="keyword" placeholder="Tìm kiếm..." />
	<button type="submit">Search</button>
</form>

<a href="category?action=new">Thêm mới</a>
<table border="1">
	<tr>
		<th>ID</th>
		<th>Name</th>
		<th>Action</th>
	</tr>
	<c:forEach var="c" items="${list}">
		<tr>
			<td>${c.id}</td>
			<td>${c.name}</td>
			<td><a href="category?action=edit&id=${c.id}">Sửa</a> <a
				href="category?action=delete&id=${c.id}">Xóa</a></td>
		</tr>
	</c:forEach>
</table>
