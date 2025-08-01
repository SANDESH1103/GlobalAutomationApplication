<%-- <%@ taglib prefix="c" uri="https://jakarta.sun.com/jsp/jstl/core"%> --%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>TestNG XML Tree View</title>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script
	src="https://cdn.jsdelivr.net/npm/sweetalert2@11.1.4/dist/sweetalert2.all.min.js"></script>
<style>
.tree {
	list-style-type: none;
}

.tree li {
	margin: 0;
	padding: 10px 5px;
	position: relative;
}

.tree li::before, .tree li::after {
	content: '';
	left: -20px;
	position: absolute;
	right: auto;
}

.tree li::before {
	border-left: 1px solid #999;
	bottom: 50px;
	height: 100%;
	top: 0;
	width: 1px;
}

.tree li::after {
	border-top: 1px solid #999;
	height: 20px;
	top: 25px;
	width: 25px;
}

.tree li span {
	background-color: #fff;
	border: 1px solid #999;
	border-radius: 4px;
	display: inline-block;
	padding: 3px 8px;
	text-decoration: none;
}

.tree li.parent_li>span {
	cursor: pointer;
}

.tree li.parent_li>span:hover, .tree li.parent_li>span:hover+ul li span
	{
	background: #eee;
	border: 1px solid #999;
	color: #000;
}

.tree li input[type="checkbox"] {
	position: absolute;
	top: 4px;
	left: -20px;
}
</style>
<style>
#loading {
	display: none;
	position: absolute;
	top: 50%;
	left: 50%;
	transform: translate(-50%, -50%);
}

.checkbox-label {
	display: block;
}

#floatingButtonContainer {
	position: fixed;
	bottom: 0;
	right: 30%; /* Place the container in the middle horizontally */
	transform: translateX(50%); /* Center the container horizontally */
	background-color: blue; /* Set the background color to blue */
	z-index: 9999; /* Ensure it's on top of other elements */
	display: none; /* Initially hide the floating button container */
	padding: 10px; /* Add padding for better appearance */
}

#remainingSpaceDisplay {
	position: fixed;
	bottom: 10px;
	right: 10px;
	background-color: #fff;
	padding: 5px;
	border: 1px solid #ccc;
	z-index: 9999;
}
</style>
<script>
	$(document)
			.ready(
					function() {

						// Function to show/hide the floating button container
						function toggleFloatingButtonContainer() {
							var $floatingButtonContainer = $('#floatingButtonContainer');
							var $btnSubmitExecution = $('#btnSubmitExecutionforCustomizedSelection');
							var scrollTop = $(window).scrollTop();

							var windowHeight = $(window).height();
							var documentHeight = $(document).height();

							// Calculate the remaining space between the button container and the bottom of the viewport
							var remainingSpace = documentHeight
									- (scrollTop + windowHeight);
							// Display the remainingSpace value in the #remainingSpaceDisplay div
							//alert('Remaining Space: ' + remainingSpace);
							$('#remainingSpaceDisplay').text(
									'Remaining Space: ' + remainingSpace);
							//     		$('#remainingSpaceDisplay').text('$floatingButtonContainer.height(): ' + $floatingButtonContainer.height() );

							// Display the floating button container when there is enough space
							//             if (remainingSpace  >= $floatingButtonContainer.height() + 20) { 
							//             	// Adjust the threshold as needed
							//                 $floatingButtonContainer.show();
							//             } else {
							//                 $floatingButtonContainer.hide();
							//             }

							// Hide both buttons when remainingSpace is zero or almost zero
							if (remainingSpace <= 10) { // Adjust the threshold as needed
								$floatingButtonContainer.hide();
								// $btnSubmitExecution.hide();
							} else {
								$floatingButtonContainer.show();
								// $btnSubmitExecution.show();
							}

							// Show/hide the original button based on its position
							//             if (scrollTop + windowHeight >= documentHeight - $btnSubmitExecution.height()) {
							//                 $btnSubmitExecution.hide();
							//             } else {
							//                 $btnSubmitExecution.show();
							//             }
						}

						// Attach the toggleFloatingButtonContainer function to the scroll event
						$(window).scroll(function() {
							toggleFloatingButtonContainer();
						});

						// Initially call the function to set the initial state
						toggleFloatingButtonContainer();
					});

	function calculateTotalSubtreeCount(selectedTestsData) {
		var totalSubtreeCount = 0;
		for (var i = 0; i < selectedTestsData.length; i++) {
			totalSubtreeCount += selectedTestsData[i].classNames.length;
		}
		return totalSubtreeCount;
	}

	//     function showConfirmation(selectedEnv) {
	//         var confirmation = window.confirm('You have selected the "' + selectedEnv + '" environment for execution. Do you wish to continue?');
	//         return confirmation;
	//     }

	function showConfirmation(selectedEnv) {
		var confirmation = window.confirm('You have selected the "'
				+ selectedEnv
				+ '" environment for execution. Do you wish to continue?');
		if (confirmation) {
			return true;
		} else {
			return false;
		}
	}

	function handleClick() {

		//     	var confirmation = showConfirmation('${selectedEnv}');
		//         if (!confirmation) {
		//             // Stop form submission
		//         	return false; 
		//         }

		// $("#myButton").prop("disabled", true);          

		//          var selectedOption = document.getElementById("testMethodsListBox").value;
		// 		    if (selectedOption === "") {
		// 		      // Invalid selection, prevent button from being disabled and form submission
		// 		      alert("Please select test case(s) from the Listbox.");
		// 		      return false;
		// 		    }
		// 		    else{

		// Disabled the button

		var totalSubtreeCount = calculateTotalSubtreeCount(selectedTestsData);
		//alert('Total Subtree Count: ' + totalSubtreeCount);

		// alert("selectedTestsData.length WHy this 222222=> " + selectedTestsData.length);

		// Check if selectedTestsData.length is greater than 30
		if (totalSubtreeCount > 3) {
			// Display a confirmation dialog

			// alert("Parth OutSIde COnfirmation => "  );
			var confirmation = window.confirm('Are you sure to execute '
					+ totalSubtreeCount + ' test cases? '
					+ '\nIt may take some time for execution.');

			if (!confirmation) {
				// The user clicked "Cancel," do nothing
				return;
			}
		}

		if (selectedTestsData.length <= 0) {
			Swal.fire('No test Case(s) selected',
					'Please select at least one "test Case" to execute.',
					'warning');
			//alert("Parag Tracker why this 00 => "  );
		} else {
			$('#selectedTestsData').val(JSON.stringify(selectedTestsData));
			// alert("Parag Tracker why this Entering to Outside function1 => "  );

			this.submit();
			// alert("Parag Tracker 2 OOOUT SIde => "  );
		}

		// document.getElementById("lstBox1Selection").disabled = true;

		// $('ul.tree :checkbox').prop('checked', true);

		//document.getElementById("btnSubmitExecutionforCustomizedSelection").disabled = true; 

		//document.getElementById("btnBackToHomePageppp").disabled = true;
		document.getElementById("btnBackToHomePage").disabled = true;
		document.getElementById("btnCustomizedSelection").disabled = true;

		document.getElementById("treeviewForm").submit();

		//             document.getElementById("btnSubmitExecutionforCustomizedSelection1").disabled = true;
		// document.getElementById("testMethodsListBox").disabled = true;

		$("#loading").show(); // Show the buffering logo        
	}

	$(document)
			.ready(
					function() {
						$(':checkbox')
								.change(
										function() {
											var isChecked = this.checked;
											$(this).siblings('ul').find(
													':checkbox').prop(
													'checked', isChecked);
											$(this)
													.parents('ul')
													.prev(':checkbox')
													.prop(
															'checked',
															function() {
																return $(this)
																		.next()
																		.find(
																				':checkbox:checked').length > 0;
															});

											if (!isChecked) {
												var testNodeCheckbox = $(this)
														.parents('li').closest(
																'ul').prev(
																':checkbox');
												var classNodeCheckboxes = $(
														this).parents('li')
														.find(':checkbox');
												if (classNodeCheckboxes.length === classNodeCheckboxes
														.filter(':checked').length) {
													testNodeCheckbox.prop(
															'checked', true);
												} else if (classNodeCheckboxes
														.filter(':checked').length === 0) {
													testNodeCheckbox.prop(
															'checked', false);
												}
											}

											// Check if any test node is unchecked and uncheck its parent test nodes
											$('.tree :checkbox')
													.each(
															function() {
																var testNodeCheckbox = $(this);
																var associatedClassCheckboxes = $(
																		this)
																		.parent()
																		.find(
																				'ul li input[type="checkbox"]');
																if (associatedClassCheckboxes.length > 0
																		&& associatedClassCheckboxes
																				.filter(':checked').length === 0) {
																	testNodeCheckbox
																			.prop(
																					'checked',
																					false);
																} else if (associatedClassCheckboxes.length > 0
																		&& associatedClassCheckboxes
																				.filter(':checked').length > 0) {
																	testNodeCheckbox
																			.prop(
																					'checked',
																					true);
																}
															});
										});

						// Dont Delete this By Parag             $('ul.tree :checkbox').prop('checked', true);

						///=======================>

						$('#treeviewForm')
								.submit(
										function(event) {
											event.preventDefault();

											var selectedTestsData = [];

											$(
													'input[name="selectedTestsNode"]:checked')
													.each(
															function() {
																var testNode = {
																	testName : $(
																			this)
																			.val(),
																	classNames : []
																};

																$(this)
																		.siblings(
																				'ul')
																		.find(
																				'input[name="selectedTests"]:checked')
																		.each(
																				function() {
																					testNode.classNames
																							.push($(
																									this)
																									.val());
																				});

																selectedTestsData
																		.push(testNode);
															});

											//                 if (selectedTestsData.length <= 0) {
											//                     Swal.fire('No tests selected', 'PP Please select at least one test to execute.', 'warning');
											//                 } else {
											//                     $('#selectedTestsData').val(JSON.stringify(selectedTestsData));
											//                     this.submit();
											//                 }
											var totalSubtreeCount = calculateTotalSubtreeCount(selectedTestsData);
											//alert('Total Subtree Count OMG: ' + totalSubtreeCount1);

											// alert("selectedTestsData.length OMGParth Inside Inside => " + selectedTestsData.length);

											// Check if selectedTestsData.length is greater than 30
											if (totalSubtreeCount > 3) {
												// Display a confirmation dialog

												// alert("Parth Inside OMG COnfirmation => "  );
												var confirmation = window
														.confirm('Are you sure to execute '
																+ totalSubtreeCount
																+ ' test cases? '
																+ '\nIt may take more time for execution.');

												if (!confirmation) {
													// The user clicked "Cancel," do nothing
													return;
												}
											}
											if (selectedTestsData.length <= 0) {
												Swal
														.fire(
																'No test Case(s) selected',
																'Please select at least one "test Case" to execute.',
																'warning');
												// alert("Parag Tracker OMG 00 => "  );

											} else {
												$('#selectedTestsData')
														.val(
																JSON
																		.stringify(selectedTestsData));
												// alert("Parag Tracker OMG Entering to function 1 => "  );
												this.submit();
												//alert("Parag Tracker OMG 2 => "  );

												document
														.getElementById("btnSubmitExecutionforCustomizedSelection").disabled = true;
												document
														.getElementById("btnFloatingExecution").disabled = true;

												document
														.getElementById("btnBackToHomePage").disabled = true;
												document
														.getElementById("btnCustomizedSelection").disabled = true;

												document
														.getElementById("btnFloatingBackToHomePage").disabled = true;
												document
														.getElementById("btnFloatingCustomizedSelection").disabled = true;
												$("#loading").show(); // Show the buffering logo       
											}
											//alert("Parag Tracker omg 3 => "  );
										});

						// alert("Parag Tracker 4 => "  );
					});
</script>
</head>
<body>
	<h1>TestNG XML Tree View</h1>

<div style="position: absolute; top: 10px; right: 10px;">
    <form action="/logout" method="post">
        <button type="submit" style="padding: 5px 10px; background-color: #f44336; color: white; border: none; border-radius: 4px; cursor: pointer;">
            Logout
        </button>
    </form>
</div>
	<!-- Display the selected environment below the heading -->
	<h3>Selected Environment:= ${selectedEnv}</h3>

	<form id="treeviewForm" action="/executeCustomizedSelectionFinal"
		method="post">
		<!--   <form id="treeviewForm" action="/executeCustomizedSelectionFinal" method="post" onsubmit="return showConfirmation('${selectedEnv}')">-->

		<input type="hidden" id="selectedTestsData" name="selectedTestsData">

		<input type="hidden" id="selectedEnv" name="selectedEnv"
			value="${selectedEnv}"> <input type="checkbox"
			id="select-all"> <label for="select-all">Select All
			TestCases </label> <br> <br>

		<ul class="tree">
			<c:forEach items="${testNGSuite}" var="testNode">
				<li><input type="checkbox" id="${testNode.testName}"
					name="selectedTestsNode" value="${testNode.testName}"> <label
					for="${testNode.testName}">${testNode.testName}</label>
					<ul>
						<c:forEach items="${testNode.classNames}" var="className">
							<li><input type="checkbox" id="${className}"
								name="selectedTests" value="${className}"> <label
								for="${className}">${className}</label></li>
						</c:forEach>
					</ul></li>
			</c:forEach>
		</ul>
		<br>

		<button id="btnSubmitExecutionforCustomizedSelection"
			onclick="handleClick()" type="submit">Execute Selected Test
			Cases</button>

		<!-- <div id="remainingSpaceDisplay1"></div> -->

		<!-- <div id="floatingButtonContainer"> -->
		<!--     <button id="btnSubmitExecutionforCustomizedSelection" onclick="handleClick()" type="submit"> Floating Execute Selected Test Cases</button> -->
		<!-- </div> -->

		<!-- Floating button container -->
		<div id="floatingButtonContainer">
			<button id="btnFloatingExecution" onclick="handleClick()"
				type="submit">Execute Selected Test Cases</button>
			<hr />

			<button id="btnFloatingBackToHomePage"
				onclick="window.location.href='automationExectionHomePage'"
				type="button">Back to Home Page</button>
			||
			<button id="btnFloatingCustomizedSelection"
				onclick="window.location.href='testNGXMLViewPart'" type="button">Back
				to Customized Module Selection Page</button>

			<!-- <button id="btnFloatingBackToHomePage" onclick="redirectToHomePage()" type="button">Back to Home Page</button>  -->
			<!--     || <button id="btnFloatingCustomizedSelection" onclick="redirectToCustomizedPage()" type="button">Back to Customized Module Selection Page</button> -->


		</div>

	</form>
	<hr />

	<button id="btnBackToHomePage"
		onclick="window.location.href='automationExectionHomePage'">Back
		to Home Page</button>
	||
	<button id="btnCustomizedSelection"
		onclick="window.location.href='testNGXMLViewPart'">Back to
		Customized Module Selection Page</button>
	<hr />
	<hr />
	<div id="loading" style="display: none;">
		<!-- buffering logo (e.g., spinner or loading animation) -->
		<img src="/images/BufferingLogo.gif" alt="Loading" />
	</div>


	<!-- 		<div id="remainingSpaceDisplay"></div> -->


</body>
</html>
