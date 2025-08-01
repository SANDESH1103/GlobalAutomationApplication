<!DOCTYPE html>
<html>
<head>
    <title>TestNG XML View</title>
    <script>
        function validateForm() {
            var uatusaEnv = document.getElementById('uatusaEnv');
            var uatcanadaEnv = document.getElementById('uatcanadaEnv');
            var qausaEnv = document.getElementById('qausaEnv');
            var qacanadaEnv = document.getElementById('qacanadaEnv');
            
            
            var testngXml = document.getElementsByName('testngXml')[0].value;

            if (!(uatusaEnv.checked || uatcanadaEnv.checked || qausaEnv.checked || qacanadaEnv.checked)) {
                alert('Please select either "USA ENV or CANADA ENV" radio button of (UAT or QA) to proceed');
                return false;
            }

            if (testngXml.trim() === '') {
                alert('Please provide TestNG XML content.');  
                return false;
            }

            // Set the hidden input field based on the selected radio button
            //document.getElementById('selectedEnv').value = usaEnv.checked ? 'USA' : 'CANADA';
            
           if (uatusaEnv.checked) {
                document.getElementById('selectedEnv').value = 'UAT_USA';
            } else if (uatcanadaEnv.checked) {
                document.getElementById('selectedEnv').value = 'UAT_CANADA';
            } else if (qausaEnv.checked) {
                document.getElementById('selectedEnv').value = 'QA_USA';
            } else if (qacanadaEnv.checked) {
                document.getElementById('selectedEnv').value = 'QA_CANADA';
            }

            return true;
        }
    </script>
</head>
<body>
    <h1>TestNG XML View</h1>
    
    
<div style="position: absolute; top: 10px; right: 10px;">
    <form action="/logout" method="post">
        <button type="submit" style="padding: 5px 10px; background-color: #f44336; color: white; border: none; border-radius: 4px; cursor: pointer;">
            Logout
        </button>
    </form>
</div>
     <hr/>
    <form action="/testNGTreeViewPart" method="post" onsubmit="return validateForm()">
    
    <h3>UAT ENVIRONMENT</h3>
       <input type="radio" name="env" id="uatusaEnv"> UAT_USA_ENV
        <br>
        <input type="radio" name="env" id="uatcanadaEnv"> UAT_Canada_ENV
        <br>
        <br>
         <hr/>
         <hr/>
       
    <h3>QA ENVIRONMENT</h3>     
       <input type="radio" name="env" id="qausaEnv">QA_USA_ENV
        <br>
        <input type="radio" name="env" id="qacanadaEnv">QA_Canada_ENV
        <br>        
        <br>
        <input type="hidden" name="selectedEnv" id="selectedEnv" value="">
        
        <textarea name="testngXml" rows="10" cols="50"  style="display: none;">
<!-- <!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">  -->
<suite name="Global Industrial"> 

<test name="OrderPlacement">
    <classes>    
        <class name="com.systemax.selenium.testcases.Checkout_QuoteCreation_Business_CC_Existing_ShipAddTestCase"/>     
        <class name="com.systemax.selenium.testcases.SearchResultByStringTestCase"/> 
     
    </classes>
</test>
<test name="QuickOrder"> 
    <classes>
         <class name="com.systemax.selenium.testcases.AccountMgmtAddressDeleteAllTestCase"/>     
     </classes>
</test> 
</suite> 
        </textarea><br>
        
        <button type="submit">Click here to View 'TestNG XML' to 'TreeView' </button>
    </form>
    
    <hr/>
    <button id="btnBackToHomePage" onclick="window.location.href='automationExectionHomePage'">Back to Home Page</button> 
    || <button id="btnCustomizedSelection" onclick="window.location.href='testNGXMLViewPart'">Back to Customized Module Selection Page</button>
    <hr/>
    <hr/>    
    <div id="loading" style="display: none;">
        <!-- buffering logo (e.g., spinner or loading animation) -->
        <img src="/images/BufferingLogo.gif" alt="Loading" />
    </div>
</body>
</html>
