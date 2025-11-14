<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib uri= "jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration success</title>
</head>
<body>
	<h2>Profile Saved Successfully :)</h2>
	<h3>Profile Created with an ID : ${requestScope.profile.id}</h3>
	<jsp:include page="index.html"></jsp:include>
	
</body>
</html>