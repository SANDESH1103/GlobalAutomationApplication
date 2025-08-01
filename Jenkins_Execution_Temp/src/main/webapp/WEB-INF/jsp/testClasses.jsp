<%-- <%@ page language="java" contentType="text/html; charset=UTF-8"    pageEncoding="UTF-8"%> --%>
<!-- <!DOCTYPE html> -->
<%-- <%@taglib uri = "http://www.springframework.org/tags/form" prefix = "form"%> --%>

 <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%-- <%@ taglib prefix="c" uri="jakarta.tags.core" %> --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Test Methods</title>
</head>
<body>
    <h2>Select a Test Module 2023:</h2>
    <form method="post" action="testMethods">
    
        <select name="testClass">
          <option value="0">-- Select Module--</option>
            <c:forEach items="${testClasses}" var="testClass">
                <option value="${testClass}">${testClass}</option>
            </c:forEach>
        </select>
        <br>
        <br>
        <input type="submit" value="Submit">
    </form>
    
    
          <hr/>
 
		<button onclick="window.location.href='automationExectionHomePage'">Back to Home Page </button>
        <hr/>
<!--       <a href="/automationExectionHomePage" target="_blank">Back To HomePage</a> -->
        <hr/>
</body>
</html>

 