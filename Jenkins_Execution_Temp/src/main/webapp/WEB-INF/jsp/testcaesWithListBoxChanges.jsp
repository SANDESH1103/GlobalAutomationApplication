<%-- <%@ page language="java" contentType="text/html; charset=UTF-8"    pageEncoding="UTF-8"%> --%>
<!-- <!DOCTYPE html> -->
<%-- <%@taglib uri = "http://www.springframework.org/tags/form" prefix = "form"%> --%>


<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%-- <%@ taglib prefix="c" uri="jakarta.tags.core" %> --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>List Boxes</title>
<link rel="stylesheet" type="text/css" href="styles.css">
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<meta charset="UTF-8">
<script>
	function handleClick() {
		// $("#myButton").prop("disabled", true);            
		var selectedOption = document.getElementById("testMethodsListBox").value;
		if (selectedOption === "") {
			// Invalid selection, prevent button from being disabled and form submission
			alert("Please select test case(s) from the Listbox.");
			return false;
		} else {

			// Disabled the button
			document.getElementById("lstBox1Selection").disabled = true;

			document.getElementById("btnSubmitExecution").disabled = true;
			document.getElementById("btnClearButton").disabled = true;
			document.getElementById("btnBackToHomePage").disabled = true;
			document.getElementById("btnListBoxChangeModel").disabled = true;
			document.getElementById("myForm").submit();

			document.getElementById("testMethodsListBox").disabled = true;
		}
		$("#loading").show(); // Show the buffering logo           
	}

	function clearListbox() {
		$("#testMethodsListBox").prop("selectedIndex", -1);
	}

	function copySelectedTestCases() {
		var selectedTestCases = [];
		var testMethodsListBox = document.getElementById("testMethodsListBox");

		// Iterate through the selected options and add their values (test case names) to the array
		for (var i = 0; i < testMethodsListBox.selectedOptions.length; i++) {
			selectedTestCases.push(testMethodsListBox.selectedOptions[i].value);
		}

		// Check if at least one test case is selected
		if (selectedTestCases.length > 0) {
			// Join the selected test case names with a newline character
			var copiedText = selectedTestCases.join('\n');

			// Create a temporary textarea element to copy the text to the clipboard
			var textarea = document.createElement('textarea');
			textarea.value = copiedText;

			// Append the textarea to the document
			document.body.appendChild(textarea);

			// Select the text in the textarea
			textarea.select();

			// Copy the selected text to the clipboard
			document.execCommand('copy');

			// Remove the temporary textarea
			document.body.removeChild(textarea);

			// Alert the user that the text has been copied
			alert('Selected test case names have been copied to the clipboard:\n'
					+ copiedText);
		} else {
			alert('No test cases selected. Please select test cases to copy.');
		}
	}

	// 		 function handleModuleCheckboxChange(checkbox) {
	// 		        var checkboxes = document.querySelectorAll('#testMethodsListBox option');
	// 		        checkboxes.forEach(function (option) {
	// 		          option.selected = checkbox.checked;
	// 		        });
	// 		      }

	function handleModuleCheckboxChange(checkbox) {
		var checkboxes = document
				.querySelectorAll('#testMethodsListBox option');
		checkboxes.forEach(function(option) {
			option.selected = checkbox.checked;
		});
	}

	function validateForm() {
		var usaEnv = document.getElementById('usaEnv');
		var canadaEnv = document.getElementById('canadaEnv');
		var testngXml = document.getElementsByName('testngXml')[0].value;

		if (!(usaEnv.checked || canadaEnv.checked)) {
			alert('Please select either "USA ENV or CANADA ENV" radio button to proceed');
			return false;
		}

		//        if (testngXml.trim() === '') {
		//            alert('Please provide TestNG XML content.');
		//            return false;
		//        }

		// Set the hidden input field based on the selected radio button
		document.getElementById('selectedEnv').value = usaEnv.checked ? 'USA'
				: 'CANADA';

		return true;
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


	<h2>Select a Test Module to display TestCase(s) Parag</h2>

	<!--       <input type="radio" name="usaEnv" id="usaEnv"> USA_ENV -->
	<!--         <br> -->
	<!--         <input type="radio" name="canadaEnv" id="canadaEnv"> Canada_ENV -->
	<!--         <br> -->
	<!--         <br> -->



	<form method="post" action="/updateTestCasesWithClassChange"
		onsubmit="return validateForm();">
		<select id="lstBox1Selection" name="list1Selection"
			onchange="this.form.submit()">
			<option value="">-- Select Test Module--</option>
			<c:forEach items="${testClasses}" var="testClass">
				<option value="${testClass}"
					${testClass == param.list1Selection ? 'selected' : ''}>${testClass}</option>
			</c:forEach>
		</select> <b> <img src="/images/backhand-index-pointing-left.gif"
			alt="Left-Handed Pointed Index Finger"
			style="width: 30px; position: relative; top: 10px;"></b> <br>
	</form>

	<form id="myForm" method="post" action="/executeTest"
		onsubmit="return validateForm();">

		<c:if test="${ShowTestMethods}">
			<h3>Your Selected Module is :=> " ${param.list1Selection} "</h3>
			<h4>Please do select the 'test-case(s)'&darr; and Click on
				'Start Execution'&darr; Button.</h4>
			<input type="text" name="testClass" value="${testClass}"
				style="display: none;">
			<select multiple name="testMethod" id="testMethodsListBox" required>
				<!--         <option value="0">-- Select test Module--</option> -->
				<c:forEach items="${testMethods}" var="testMethod">
					<option value="${testMethod}">${testMethod}</option>
				</c:forEach>
			</select>
			<br>
			<label class="checkbox-label"> <input type="checkbox"
				onchange="handleModuleCheckboxChange(this)"> Select All Test
				Cases(if required)
			</label>
			<br>
			<br>
			<button id="btnSubmitExecution" onclick="handleClick()" type="submit">
				Start Execution</button> 
		       || <button id="btnClearButton" type="button"
				onclick="clearListbox()">Reset 'Listbox' Selection</button>
		       || <button id="btnCopyTCName" type="button"
				onclick="copySelectedTestCases()">Copy 'TestCase' Name</button>
			<br>
		</c:if>
	</form>
	<hr />
	<button id="btnBackToHomePage"
		onclick="window.location.href='automationExectionHomePage'">Back
		to Home Page</button>
	||
	<button id="btnListBoxChangeModel"
		onclick="window.location.href='listBoxChangeModel'">Back to
		Module Selection Page</button>
	<hr />
	<hr />
	<div id="loading" style="display: none;">
		<!-- buffering logo (e.g., spinner or loading animation) -->
		<img src="/images/BufferingLogo.gif" alt="Loading" />
	</div>
</body>
</html>
