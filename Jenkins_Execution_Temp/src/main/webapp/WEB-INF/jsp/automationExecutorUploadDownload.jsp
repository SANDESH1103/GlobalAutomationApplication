 <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%> 
<%-- <%@ taglib prefix="c" uri="jakarta.tags.core" %> --%>
<html>
<head>
<title>File Upload/Download Example</title>

<script>
	function showSuccessMessage() {
		alert("File uploaded successfully!");
	}
	<c:if test="${successUpload}">
	showSuccessMessage();
	</c:if>
</script>

</head>
<body>
	<h1>'Test-Input-File' Upload/Download Section</h1>

	<form method="POST" action="/upload" enctype="multipart/form-data">
		<input type="file" name="file" /> <input type="submit" value="Upload" />

		<c:if test="${successUploadMsg}">
			<p style="color: green;">File Uploaded Successfully !!!</P>
		</c:if>

	</form>
	<hr />

	UAT Input File ::::>>
	<a href="/downloadInputExcelFile_UAT">Download UAT
		'Test-Input-File' Excel File</a>
	<hr />
	QA Input File ::::>>
	<a href="/downloadInputExcelFile_QA">Download QA 'Test-Input-File'
		Excel File</a>
	<hr />

	<button onclick="window.location.href='automationExectionHomePage'">
		Back to Home Page</button>
	<hr />
	<hr />
</body>
</html>

