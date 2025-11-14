<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib uri= "jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display Profiles</title>
</head>
<body>
<div class="container-fluid">
	<h1>List of profiles</h1>
	<hr />
		<table class = "table">
			<thead>
				<tr><th>Id</th><th>Name</th><th>Gender</th><th>Phone</th></tr>
			</thead>
			<tbody>
				<c:forEach items = "${requestScope.profiles}" var = "p">
					<tr>
						<td>${p.id}</td>
						<td>${p.name}</td>
						<td>${p.gender}</td>
						<td>${p.phone}</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
</div>
</body>
</html>