<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>City</title>

</head>
<body>
	<form action="CountryCode" method="post">

		<span style="color:red">*</span>
		<input type="text" name="countryCode" value="${CountryCode }">
		<input type="submit" value="送出">
		<c:if test="${not empty errMsg}">
		    <p style="color:red;">${errMsg}</p>
		</c:if>
	</form>
	<hr/>
	<table border="1">
		<tr>
			<td>ID</td>
			<td>城市</td>
			<td>國家</td>
			<td>縣市</td>
			<td>人口</td>
		</tr>
		<c:if test="${not empty rsData }">
			<c:forEach items="${rsData}" var="item" varStatus="status">
				<tr>
					<td>${item.ID }</td>
					<td>${item.Name }</td>
					<td>${item.CountryCode }</td>
					<td>${item.District }</td>
					<td>${item.Population }</td>
				</tr>
			</c:forEach>
		</c:if>
	</table>
</body>
</html> 