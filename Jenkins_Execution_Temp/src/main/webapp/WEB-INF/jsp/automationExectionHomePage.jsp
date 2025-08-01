<%@page import="com.systemax.selenium.action.GlobalVariables"%>
<%@page import="jakarta.servlet.http.HttpSession"%>
<%@page import="jakarta.servlet.http.HttpServletRequest"%>
<%@page import="java.net.http.HttpRequest"%>
<%@page import="org.springframework.security.core.Authentication"%>
<%@page
	import="org.springframework.security.core.context.SecurityContextHolder"%>
<%@page import="com.systemax.selenium.constants.ConstantMain"%>
<%@page import="java.io.File"%>
<html>

<head>
<title>Automation Web Application</title>

<h1>'Test Automation Execution' Home Page Section</h1>

</head>

<body>


	<div style="position: absolute; top: 10px; right: 10px;">
		<form action="/logout" method="post">
			<button type="submit"
				style="padding: 5px 10px; background-color: #f44336; color: white; border: none; border-radius: 4px; cursor: pointer;">
				Logout</button>
		</form>
	</div>
	<%
	Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	String username = authentication.getName();
	Object credentials = authentication.getCredentials();
	session.setAttribute("username", username);
	session.setAttribute("sessionid", session.getId());
	session.setAttribute("ExcelPath",
			GlobalVariables.projectFolderPath + "//src//test//resources//MSWEBTestData_" + username + ".xlsm");
	session.setAttribute("ChgPwdExcelPath",
			GlobalVariables.projectFolderPath + "//src//test//resources//ChangePasswordTC_" + username + ".xlsm");
	session.setAttribute("ScreenshotPath",
			GlobalVariables.projectFolderPath + "//SCREENSHOTS" + File.separator + ConstantMain.TimeStamp_MMYYYY
			+ File.separator + ConstantMain.TimeStamp_MMDDYYYY + File.separator
			+ session.getAttribute("sessionid"));
	session.setAttribute("ReportsPath", GlobalVariables.projectFolderPath + "//CustomReports//test-output" + File.separator
			+ session.getAttribute("sessionid") + File.separator + ConstantMain.TimeStamp_MMDDYYYY + File.separator);
	%>
	<%-- 	   <h3>Welcome '<B> ${name} !!! '</B> to 'Test Automation Execution Tool'</h3>  --%>
	<h3>
		Welcome '<B> <%=username%> !!! '
		</B> to 'Test Automation Execution Tool'
		<%-- 		            <%=strSessionID %>       --%>
	</h3>

	<BR />

	<hr />

	1.
	<B><a href="/ExcelUploadDownload"> Click Here </a></B> to Upload and
	Download Test-Input Excel File.

	<hr />

	<!-- 2.<B> <a href="/listBoxChangeModel"> Click Here to Execute Test Cases. </a></B>  <b>   <img src="/images/backhand-index-pointing-left.gif" alt="Left-Handed Pointed Index Finger" style="width: 30px;position: relative;top: 10px;"></b>
	     <hr/>	    -->
	<!-- 	    3.<B> <a href="/testClasses"> Click Here </a></B> to Execute Test Cases . <b><<</b> 
	    <hr/>-->
	2.
	<B> <a href="/testNGXMLViewPart">Click Here for Customized
			Testcase Execution. </a></B>
	<b> <img src="/images/backhand-index-pointing-left.gif"
		alt="Left-Handed Pointed Index Finger"
		style="width: 30px; position: relative; top: 10px;"></b>
	<hr />


</body>

</html>