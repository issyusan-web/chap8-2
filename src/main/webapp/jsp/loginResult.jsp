<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>ログイン結果</title>
<link rel="stylesheet" type="text/css" href="/chap8_2/css/style.css" />
</head>

<body>
	<h2>ログイン結果</h2>
	<%
	String name = (String) session.getAttribute("name");
	%>
	<p>
		ようこそ、<%=name%>さん！
	</p>
</body>

</html>