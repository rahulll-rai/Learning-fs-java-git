<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="/LoginSystem/RegisterServlet" name="f2" method="post" onSubmit="return validate()">
		Enter Name: <input type="text" name="n"/><br>
		Enter UserName: <input type="text" name="un"/><br>
		Enter Password: <input type="password" name="pass"><br>
		Retype Password: <input type="password" name="pass1"><br>
		<input type="submit" value="Submit"/>
	</form>
		<script>
		function validate(){
			let x1 = document.f2.un.value;
			if(x1 == null || x1 == ""){
				alert("Username should not be empty");
				return false;
			}
			let x2 = document.f2.pass.value
			if(x2 == null || x2 == ""){
				alert("Password should not be empty");
				return false;
			}
			let x3 = document.f2.pass1.value
			if(x2 != x3){
				alert("Password should be same");
				return false;
			}
			let x4 = document.f2.n.value;
			if(x4 == null || x4 == ""){
				alert("Name should not be empty");
				return false;
			}
		}
	</script>
</body>
</html>