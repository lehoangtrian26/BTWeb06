<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<h2>Chào mừng User!</h2>

<!-- Danh sách Category -->
<h3>Danh mục</h3>
<ul>
	<c:forEach var="c" items="${categories}">
		<li>${c.name}</li>
	</c:forEach>
</ul>

<!-- Danh sách Video -->
<h3>Danh sách Video</h3>
<table border="1" cellpadding="5">
	<tr>
		<th>ID</th>
		<th>Tiêu đề</th>
		<th>URL</th>
		<th>Danh mục</th>
	</tr>
	<c:forEach var="v" items="${videos}">
		<tr>
			<td>${v.id}</td>
			<td>${v.title}</td>
			<td><a href="${v.url}" target="_blank">Xem</a></td>
			<td>${v.category.name}</td>
		</tr>
	</c:forEach>
</table>
