<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page contentType="text/html;charset=UTF-8" language="java"%>

<div class="container mt-4">
	<h2 class="mb-3">Update Profile</h2>

	<form action="<c:url value='/updateProfile'/>" method="post"
		enctype="multipart/form-data">
		<div class="mb-3">
			<label class="form-label">Full Name</label> <input type="text"
				name="fullname" class="form-control"
				value="${sessionScope.user.fullname}">
		</div>

		<div class="mb-3">
			<label class="form-label">Phone</label> <input type="text"
				name="phone" class="form-control" value="${sessionScope.user.phone}">
		</div>

		<div class="mb-3">
			<label class="form-label">Profile Image</label> <input type="file"
				name="image" class="form-control">
			<c:if test="${not empty sessionScope.user.image}">
				<div class="mt-2">
					<img src="<c:url value='/uploads/${sessionScope.user.image}'/>"
						alt="Profile" width="120" class="rounded">
				</div>
			</c:if>
		</div>

		<button type="submit" class="btn btn-primary">Update</button>
	</form>
</div>
