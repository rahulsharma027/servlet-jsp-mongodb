<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %> 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Handler</title>
</head>
<body>
	<c:if test="${requestScope.up_profile != null}">
        <h2>Profile Updated Successfully</h2>
        <h3>Profile with ID: ${requestScope.up_profile.id} was Updated Successfully.</h3>
    </c:if>
    <c:if test="${requestScope.up_profile == null}">
        <h2>Profile Update Failed!</h2>
        <h3>Profile was Not Updated check update id and try again</h3>
    </c:if>
    <jsp:include page="index.html"></jsp:include>
</body>
</html>
