<html>
<script type="text/javascript">
var userName=document.getElementByName("name").value;

</script>
<head>
<title>First Web Application</title>
</head>


<body>

	<h1>Welcome to Web-Automation Executor</h1>


	<font color="red">${errorMessage}</font>
	<form method="post">
<!-- 		User Name : <input type="text" name="name" value="AutomationUser" /> -->
		User Name : <input type="text" name="name" value="Automation"/>
		
		<br> User Password : <input type="text" name="password"
			value="Test" /> <br> <input type="submit" />
	</form>
</body>

</html>

