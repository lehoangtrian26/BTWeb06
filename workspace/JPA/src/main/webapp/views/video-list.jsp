<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<h2>Danh sách Video</h2>

<!-- Form tìm kiếm -->
<form method="get" action="video">
	<input type="hidden" name="action" value="search" /> <input type="text"
		name="keyword" placeholder="Tìm kiếm tiêu đề..." />
	<button type="submit">Search</button>
</form>

<!-- Form thêm video -->
<form method="post" action="video">
	<input type="hidden" name="action" value="add" /> <input type="text"
		name="title" placeholder="Tiêu đề" required /> <input type="text"
		name="url" placeholder="URL" required />
	<button type="submit">Thêm Video</button>
</form>

<br />

<table border="1" cellpadding="5">
	<tr>
		<th>ID</th>
		<th>Tiêu đề</th>
		<th>URL</th>
		<th>Thao tác</th>
	</tr>
	<c:forEach var="v" items="${list}">
		<tr>
			<td>${v.id}</td>
			<td>${v.title}</td>
			<td><a href="${v.url}" target="_blank">Xem</a></td>
			<td><a href="video?action=edit&id=${v.id}">Sửa</a> <a
				href="video?action=delete&id=${v.id}">Xóa</a></td>
		</tr>
	</c:forEach>
</table>
