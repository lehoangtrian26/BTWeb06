<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page contentType="text/html; charset=UTF-8"%>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm">
	<div class="container-fluid">
		<!-- Logo hoặc tên website -->
		<a class="navbar-brand fw-bold" href="#"> MyApp </a>

		<!-- Toggle cho mobile -->
		<button class="navbar-toggler" type="button" data-bs-toggle="collapse"
			data-bs-target="#navbarContent" aria-controls="navbarContent"
			aria-expanded="false" aria-label="Toggle navigation">
			<span class="navbar-toggler-icon"></span>
		</button>

		<!-- Menu bên phải -->
		<div class="collapse navbar-collapse" id="navbarContent">
			<ul class="navbar-nav ms-auto mb-2 mb-lg-0">
				<!-- Nếu đăng nhập rồi thì hiển thị tên user -->
				<c:if test="${not empty sessionScope.user}">
					<li class="nav-item"><a class="nav-link text-light"
						href="<c:url value='/profile.jsp'/>"> Xin chào,
							${sessionScope.user.username} </a></li>

				</c:if>
			</ul>
		</div>
	</div>
</nav>
