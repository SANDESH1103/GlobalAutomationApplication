<%-- <%@ page language="java" contentType="text/html; charset=UTF-8"    pageEncoding="UTF-8"%> --%>
<!-- <!DOCTYPE html> -->
<%-- <%@taglib uri = "http://www.springframework.org/tags/form" prefix = "form"%> --%>

 <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%> 
<%-- <%@ taglib prefix="c" uri="jakarta.tags.core" %> --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
     <title>My Page</title>
    <link rel="stylesheet" type="text/css" href="styles.css">
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>    
	<meta charset="UTF-8">
<title>Test Methods Selection </title>

<!--    <link rel="stylesheet" type="text/css" href="styles.css"> -->
   
   
  <script>
 

function handleClick() {
            $("#myButton").prop("disabled", true); // Disable the button
            $("#loading").show(); // Show the buffering logo
           
            // Perform your asynchronous operation here (e.g., AJAX call)
            // Once the operation is complete, you can enable the button and hide the buffering logo
        }
    </script> 
    
    <style>
        #loading {
            display: none;
            position: absolute;
            top: 50%;
            left: 50%;
            transform: translate(-50%, -50%);
        }
    </style>
</head> 
<body>
 
 
    <h2>Select a Test Case Method s:</h2>
    <form id="myForm"  method="post" action="executeTest">
    
    <input type="text" name="testClass" value="${testClass}">
        <select name="testMethod">
            <c:forEach items="${testMethods}" var="testMethod">
                <option value="${testMethod}">${testMethod}</option>
            </c:forEach>
        </select>
        <br>
          
<!--         <input id="myButton"  type="submit"  onclick="handleClick()" > -->




     
    <button id="btnSubmitExecution" onclick="handleClick()">Submit To Execute Test Case(s)</button>
    
 
  	 
    </form>
          <hr/>
 
		<button onclick="window.location.href='automationExectionHomePage'">Back to Home Page</button> || <button onclick="window.location.href='testClasses'">Back to Module Selection Page</button>
        <hr/>
<!--       <a href="/automationExectionHomePage" target="_blank">Back To HomePage</a> -->
        <hr/>
    
       <div id="loading" style="display: none;">
        <!-- buffering logo (e.g., spinner or loading animation) -->
         <img src="/images/BufferingLogo.gif" alt="Loading" />
    </div>
    
    
</body>
</html>