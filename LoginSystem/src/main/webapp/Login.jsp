<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="/LoginSystem/LoginServlet" name="f1" method="post" onSubmit="return validate()">
		Enter UserName: <input type="text" name="un"/><br>
		Enter Password: <input type="password" name="pass"><br>
		<input type="submit" value="Submit"/>
	</form>
	<p>click here to <a href="Register.jsp">register</a>
	<script>
		function validate(){
			let x1 = document.f1.un.value;
			if(x1 == null || x1 == ""){
				alert("Username should not be empty");
				return false;
			}
			let x2 = document.f1.pass.value
			if(x2 == null || x2 == ""){
				alert("Password should not be empty");
				return false;
			}
		}
	</script>
</body>
</html>