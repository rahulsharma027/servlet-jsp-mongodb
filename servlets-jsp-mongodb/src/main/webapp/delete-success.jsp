<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %> 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Delete Handler</title>
</head>
<body>

    <c:if test="${requestScope.del_count > 0}">
        <h2>Profile Deleted!</h2>
        <h3>Profile with ID: ${requestScope.deletedId} was Deleted Successfully.</h3>
    </c:if>

    <c:if test="${requestScope.del_count == 0}">
        <h2>Delete Failed</h2>
        <h3>No profile found with ID: ${requestScope.deletedId}.</h3>
    </c:if>

    <jsp:include page="index.html"></jsp:include>
</body>
</html>