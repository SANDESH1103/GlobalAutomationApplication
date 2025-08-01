<%-- <%@ page language="java" contentType="text/html; charset=UTF-8"    pageEncoding="UTF-8"%> --%>
<!-- <!DOCTYPE html> -->
<%-- <%@taglib uri = "http://www.springframework.org/tags/form" prefix = "form"%> --%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%> 
<%-- <%@ taglib prefix="c" uri="jakarta.tags.core" %> --%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<script>
    function downloadReportScreenShots1() {
        // Retrieve the error message from the model attribute
        var errorMessage = "${errorMessage}";

        // Check if the error message is not empty
        if (errorMessage.trim().length > 0) {
            // Display the error message in a pop-up alert box
            alert(errorMessage);
            return false; // Prevent the link from being followed
        }

        return true; // Allow the link to be followed and initiate the download
    }
    
   
    function downloadReportScreenShots() {
      // Check if the folder path exists
      if (folderPathExists()) {
        return true; // Allow the link to be followed
      } else {
        alert("Failurer Testcase(s) screen-shot doesn't exist!"); // Display the alert message
        return false; // Prevent the link from being followed
      }
    }

    function folderPathExists() {
      // Perform an AJAX request to check if the folder path exists
      // Replace '/checkFolderPath' with your server-side endpoint that checks if the folder path exists
      var xhr = new XMLHttpRequest();
      xhr.open('GET', '/checkFolderPath', false); // synchronous request
      xhr.send();

      return xhr.status === 200; // Assuming the server responds with a 200 status code if the folder path exists
    }
</script>

<title>Test Case is executing... </title>
</head>
<body>

<div style="position: absolute; top: 10px; right: 10px;">
    <form action="/logout" method="post">
        <button type="submit" style="padding: 5px 10px; background-color: #f44336; color: white; border: none; border-radius: 4px; cursor: pointer;">
            Logout
        </button>
    </form>
</div>
    <h2>Selected Test Case is Executed</h2>
    <form method="post" action="executeTest">
<!--         <select name="testClass"> -->
<%--             <c:forEach items="${testMethods}" var="testMethod"> --%>
<%--                 <option value="${testMethod}">${testMethod}</option> --%>
<%--             </c:forEach> --%>
<!--         </select> -->
<!--         <br> -->
<!--         <br> -->
<!--         <input type="submit" value="Submit"> -->
    </form>
<!--      <h3>Test Results1</h3> -->
<%--     <p>${report}</p> --%>
    
     <h3>Test Results</h3>
    <p>${executionDetails}</p>
    
    
     <%-- Provide the download link for the emailable-report.html --%>
    <c:if test="${not empty reportPath}">
        <a href="${reportPath}" download>Download Report</a>
          <a href="${reportPath}" download>Download Report</a>
    </c:if>
    
     
     <c:if test="${success}">
		    <%-- Show loading.jsp if loading state is true --%>	    
		    

<!--           <img src="/images/BufferingLogo.gif" alt="Loading" /> -->
		     
		  <a href="/downloadHTMLReportFile">Download 'HTML Report File' To your Machine  </a>  or   
      
          <a href="/openHTMLReportFileInTab" target="_blank">Open 'HTML Report File' At Browser's TAB</a>
      <hr/>     
<!--      <br> <a href="/downloadReportScreenShotsFolder">Download 'Failure ScreenShots' To your Machine  </a> -->
     
     <br> <a href="/downloadReportScreenShotsFolder" onclick="return downloadReportScreenShots()">
    Download 'Failure ScreenShots' To your Machine  </a>
        <hr/>
      	    
		</c:if>
		
		<c:if test="!${success}">
		    <%-- Show the main content if loading state is false --%>
		    <%-- Display your main page content here --%>
<!-- 		    ...sanyasi -->
		</c:if>     
         <hr/> 
		<button onclick="window.location.href='automationExectionHomePage'">Back to Home Page </button>
		 
		<c:choose>
    <c:when test="${!CustomizedExecution}">
        <button onclick="window.location.href='listBoxChangeModel'">Back to Module Selection Page</button>
    </c:when>
    <c:otherwise>
        <button id="btnCustomizedSelection" onclick="window.location.href='testNGXMLViewPart'">Back to Customized Module Selection Page</button>
    </c:otherwise>
</c:choose>
<hr/>
  		
  		
  		
</body>
</html>