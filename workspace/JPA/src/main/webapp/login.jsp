<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<!DOCTYPE html>
<html>
<head>
<title>Login</title>
<style>
body {
	font-family: Arial, sans-serif;
	background: #f0f2f5;
	display: flex;
	justify-content: center;
	align-items: center;
	height: 100vh;
}

.login-container {
	background: #fff;
	padding: 30px;
	border-radius: 12px;
	box-shadow: 0 4px 10px rgba(0, 0, 0, 0.15);
	width: 350px;
}

.login-container h2 {
	text-align: center;
	margin-bottom: 20px;
	color: #333;
}

.login-container input[type="text"], .login-container input[type="password"]
	{
	width: 100%;
	padding: 12px;
	margin: 8px 0 16px;
	border: 1px solid #ccc;
	border-radius: 8px;
	box-sizing: border-box;
}

.login-container input[type="submit"] {
	width: 100%;
	background: #4CAF50;
	color: white;
	padding: 12px;
	border: none;
	border-radius: 8px;
	cursor: pointer;
	font-size: 16px;
}

.login-container input[type="submit"]:hover {
	background: #45a049;
}

.error {
	color: red;
	text-align: center;
	margin-bottom: 10px;
	font-size: 14px;
}
</style>
</head>
<body>
	<div class="login-container">
		<h2>Đăng nhập</h2>

		<% String error = request.getParameter("error");
       if (error != null) {
           if ("invalid".equals(error)) { %>
		<div class="error">Sai username hoặc password!</div>
		<% } else if ("role".equals(error)) { %>
		<div class="error">Không xác định được quyền đăng nhập!</div>
		<% }
       }
    %>

		<form action="<%= request.getContextPath() %>/login" method="post">
			<input type="text" name="username" placeholder="Tên đăng nhập"
				required> <input type="password" name="password"
				placeholder="Mật khẩu" required> <input type="submit"
				value="Đăng nhập">
		</form>
	</div>
</body>
</html>
