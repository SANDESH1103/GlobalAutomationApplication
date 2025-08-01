package com.systemax.selenium.controller;
// TestngController.java

import java.io.File;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//import ja.xml.parsers.DocumentBuilder;
//import jakarta.xml.parsers.DocumentBuilderFactory;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.TestListenerAdapter;
import org.testng.TestNG;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.systemax.selenium.action.GlobalVariables;
import com.systemax.selenium.controller.TestngController2.TestCase;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.service.TestNGService;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.SessionUtils;

import jakarta.servlet.http.HttpSession;

@Controller
public class AutomationExecutorCustomizedSelectionController {

	@Value("${testng.config.path}")
	private String testngConfigPath;

	@Value("${testng.config.uatusa.path}")
	private String testngConfiguatusaPath;

	@Value("${testng.config.uatcanada.path}")
	private String testngConfiguatcanadaPath;

	@Value("${testng.config.qausa.path}")
	private String testngConfigqausaPath;

	@Value("${testng.config.qacanada.path}")
	private String testngConfigqacanadaPath;

	@SuppressWarnings("unused")
	@Autowired
	private TestNGService testNGService;
	HttpSession session;
	@GetMapping("/map1")
	public String showTestNGForm() {
		return "testNGtree";
	}

	@GetMapping("/testNGXMLViewPart")
	public String showTestNGForm2() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String strUserName=authentication.getName();
		//System.out.println("User => "+strUserName+" logged in at --> "+CommonMethods.getCurrentDateTimeMMDDHHSS());
		//ExcelUtils.handleExcelUploadDynamically();
		
		//session.setAttribute("ExcelPath",GlobalVariables.projectFolderPath+"//src//test//resources//MSWEBTestData_"+strUserName);
		return "testNGXMLView";
	}
	
	public static void handleExcelUploadDynamically(HttpSession session) {

		
		GlobalVariables.MainDataExcelPath= GlobalVariables.projectFolderPath
				+ "//src//test//resources//MSWEBTestData.xlsm";
		try {
			if(GlobalVariables.userName.equalsIgnoreCase("Sandesh")) {
				GlobalVariables.MainDataExcelPath= GlobalVariables.projectFolderPath
						+ "//src//test//resources//MSWEBTestData_Sandesh.xlsm";
			}else if(GlobalVariables.userName.equalsIgnoreCase("Rohit")) {
				GlobalVariables.MainDataExcelPath = GlobalVariables.projectFolderPath
						+ "//src//test//resources//MSWEBTestData_Rohit.xlsm";
			}
	
			
		}catch(Exception e) {
			System.out.println("Excel not upload sucessfully..");
			Assert.assertTrue(false,"Excel uploaded sucessfully..");
			//return "login";
			
		}
		System.out.println("Main test data excel path --> "+GlobalVariables.MainDataExcelPath);
		//return "automationExectionHomePage";
	}

	@RequestMapping("/executeCustomizedSelectionFinal")
	public ModelAndView executeCustomizedSelectionNew(@RequestParam("selectedTestsData") String selectedTestsData,
			@RequestParam("selectedEnv") String selectedURLEnv) throws ClassNotFoundException {

		System.out.println("selectedURLEnv  => " + selectedURLEnv);

		@SuppressWarnings("serial")
		List<TestNode> testNodes = new Gson().fromJson(selectedTestsData, new TypeToken<List<TestNode>>() {
		}.getType());

		// Create a TestNG XML suite
		XmlSuite xmlSuite = new XmlSuite();
		xmlSuite.setName("Customized Test Suite");

		if (selectedURLEnv != null) {
			if (selectedURLEnv.toLowerCase().contains("uat")) {
				GlobalVariables.environmentFromController = "UAT";
			} else if (selectedURLEnv.toLowerCase().contains("qa")) {
				GlobalVariables.environmentFromController = "QA";
			} else if (selectedURLEnv.toLowerCase().contains("globalindustrial.")) {
				GlobalVariables.environmentFromController = "PROD";
			} else {
				GlobalVariables.environmentFromController = "UAT";
			}

		}

		// GlobalVariables.environmentFromController = "QA";
		GlobalVariables.urlEnvironmentFromController = selectedURLEnv;
		// Map<String, String> suiteParameters = new HashMap<>();
		// suiteParameters.put("selectedEnv", selectedEnv);
		// suiteParameters.put("baseUrl", "https://uatgecmsus.systemax.com/");
		// xmlSuite.setParameters(suiteParameters);

		String strTestcaseRelativePath = "com.systemax.selenium.testcases.";
		String strExcutionReportDirectoryPath=(String) SessionUtils.getSessionAttribute("ReportsPath");
		ModelAndView model = new ModelAndView("testResult");

		// Deleting Folder
		//String folderName = "SCREENSHOTS";
		//String ScreenShotsFolderPath = GlobalVariables.projectFolderPath + File.separator + folderName;
		// deleteFolderPath(ScreenShotsFolderPath);

		//WebDriver driver;
		//System.setProperty("webdriver.chrome.driver", "c:\\SeleniumWebDrivers\\".concat("chromedriver.exe"));

		//ChromeOptions options = new ChromeOptions();
		// options.addArguments("--incognito");

		// DesiredCapabilities desiredCapabilities = DesiredCapabilities.chrome();
		// desiredCapabilities.setCapability(ChromeOptions.CAPABILITY, options);

		// options.setCapability(ChromeOptions.CAPABILITY, options);

		TestListenerAdapter listener = new TestListenerAdapter();
		TestNG testNG = new TestNG();
		testNG.setOutputDirectory(strExcutionReportDirectoryPath);
		// Create a map to store test names and associated class names
		Map<String, List<String>> testNameToClassNames = new HashMap<>();

		// Iterate over the selected test nodes and populate the map
		for (TestNode testNode : testNodes) {
			String testName = testNode.testName;
			List<String> classNames = testNameToClassNames.getOrDefault(testName, new ArrayList<>());

			classNames.addAll(testNode.classNames);
			testNameToClassNames.put(testName, classNames);
		}

		// Create XML tests based on the map entries
		for (Map.Entry<String, List<String>> entry : testNameToClassNames.entrySet()) {
			String testName = entry.getKey();
			List<String> classNames = entry.getValue();

			// Create a TestNG XML test and add it to the suite
			XmlTest xmlTest = new XmlTest(xmlSuite);
			xmlTest.setName(testName);

			// Add the associated class names to the XML test
			List<XmlClass> xmlClasses = new ArrayList<>();
			for (String className : classNames) {
				XmlClass xmlClass = new XmlClass(strTestcaseRelativePath + className);
				xmlClasses.add(xmlClass);
			}
			xmlTest.setXmlClasses(xmlClasses);
		}

		// Perform the TestNG execution with the updated XML
		// TestNG testNG = new TestNG();
		// TestListenerAdapter listener = new TestListenerAdapter();
		testNG.addListener(listener);
		testNG.setXmlSuites(Collections.singletonList(xmlSuite));
		testNG.run();
		List<ITestResult> results = listener.getPassedTests();
		results.addAll(listener.getFailedTests());
		results.addAll(listener.getSkippedTests());

		// Convert the results to a string
		String executionDetails = convertResultsToString(results);

		// Add the execution details to the model
		model.addObject("executionDetails", executionDetails);

		model.addObject("loading", true);
		model.addObject("CustomizedExecution", true);

		if (!executionDetails.toLowerCase().contains("failed")) {
			model.addObject("success", true);
		} else {
			model.addObject("success", true);
		}

		return model;
	}

	// @SuppressWarnings({ "deprecation", "unused" })
	@RequestMapping(value = "/executeCustomizedSelection")
	public ModelAndView executeCustomizedSelection(@RequestParam("selectedTestsNode") String selectedTestsNodep,

			@RequestParam(value = "selectedTestsNode", required = false) List<String> selectedTestsNode,
			@RequestParam(value = "selectedTests", required = false) List<String> selectedTests)
			throws ClassNotFoundException {

		String strTestcaseRelativePath = "com.systemax.selenium.testcases.";
		// System.out.println("testClassp => " + testClassp);
		// System.out.println("testMethods => " + testMethods);

		ModelAndView model = new ModelAndView("testResult");
		// model.addObject("testClassp", testClassp);
		// model.addObject("testMethods", testMethods);

		// Deleting Folder
		//String folderName = "SCREENSHOTS";
		//String ScreenShotsFolderPath = GlobalVariables.projectFolderPath + File.separator + folderName;

		// deleteFolderPath(ScreenShotsFolderPath);

//		WebDriver driver;
//		System.setProperty("webdriver.chrome.driver", "c:\\SeleniumWebDrivers\\".concat("chromedriver.exe"));

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");

		// DesiredCapabilities desiredCapabilities = DesiredCapabilities.chrome();
		// desiredCapabilities.setCapability(ChromeOptions.CAPABILITY, options);

		// options.setCapability(ChromeOptions.CAPABILITY, options);

		TestListenerAdapter listener = new TestListenerAdapter();
		TestNG testNG = new TestNG();

		////////////////////

		// String[] testMethods = testMethod;

		// Class<?>[] testClasses = new Class<?>[testMethods.length];
		Class<?>[] testClasses = new Class<?>[selectedTests.size()];

		// for (int i = 0; i < testMethods.length; i++) {
		// if (!testMethods[i].toString().contains(strTestcaseRelativePath)) {
		// testClasses[i] = Class.forName(strTestcaseRelativePath +
		// testMethods[i]);
		// } else {
		// testClasses[i] = Class.forName(testMethods[i]);
		// }
		// }

		// com.systemax.selenium.testcases

		for (int i = 0; i < selectedTests.size(); i++) {
			if (!selectedTests.get(i).toString().contains(strTestcaseRelativePath)) {
				testClasses[i] = Class.forName(strTestcaseRelativePath + selectedTests.get(i));
			} else {
				testClasses[i] = Class.forName(selectedTests.get(i));
			}
		}
		// testNG.setTestClasses(new Class[] { Class.forName(testMethod) });
		// selectedTests

		// testNG.setTestClasses(testClasses);

		// testNG.setTestClasses(testClasses);

		testNG.setTestNames(selectedTestsNode);

		///////////////

		testNG.addListener(listener);
		testNG.run();

		List<ITestResult> results = listener.getPassedTests();
		results.addAll(listener.getFailedTests());
		results.addAll(listener.getSkippedTests());

		// Convert the results to a string
		String executionDetails = convertResultsToString(results);

		// Add the execution details to the model
		model.addObject("executionDetails", executionDetails);

		model.addObject("loading", true);

		if (!executionDetails.toLowerCase().contains("failed")) {
			model.addObject("success", true);
		} else {
			model.addObject("success", true);
		}

		return model;

		// return "redirect:/";
	}

	// @PostMapping("/executeCustomizedSelectionttm")
	// public void executeCustomizedSelection(@RequestParam("selectedTestsData")
	// String selectedTestsData) {
	// // Parse the JSON string into a list of test nodes and associated
	// // classes
	// List<TestNode> testNodes = new Gson().fromJson(selectedTestsData, new
	// TypeToken<List<TestNode>>() {
	// }.getType());
	//
	// // Update your TestNG XML format using the selected test data
	// // ...
	//
	// TestListenerAdapter listener = new TestListenerAdapter();
	//
	// // Perform the TestNG execution with the updated XML
	// TestNG testNG = new TestNG();
	// testNG.addListener(listener);
	// // testNG.setXmlSuite(xmlSuite);
	// testNG.run();
	// }

	// @RequestMapping(value = "/executeCustomizedSelectiontemp", method =
	// RequestMethod.POST)
	// public ModelAndView
	// executeCustomizedSelection(@RequestParam("testNodeMap") Map<String,
	// List<String>> testNodeMap)
	// throws ClassNotFoundException {
	//
	// System.out.println("Hi hello");
	//
	// return null;
	// // Perform further processing with the testNodeMap and selectedTests
	//
	// // Return the appropriate ModelAndView
	// }

	// @PostMapping("/executeCustomizedSelectionFinalOld")
	// public void
	// executeCustomizedSelectionFinal(@RequestParam("selectedTestsData") String
	// selectedTestsData) {
	// // Parse the JSON string into a list of test nodes and associated
	// // classes
	// List<TestNode> testNodes = new Gson().fromJson(selectedTestsData, new
	// TypeToken<List<TestNode>>() {
	// }.getType());
	//
	// // Create a TestNG XML suite
	// XmlSuite xmlSuite = new XmlSuite();
	// xmlSuite.setName("Customized Test Suite");
	//
	// // Create a TestNG XML test and add it to the suite
	// XmlTest xmlTest = new XmlTest(xmlSuite);
	// xmlTest.setName("Customized Test");
	// String strTestcaseRelativePath = "com.systemax.selenium.testcases.";
	//
	// // Add the selected test nodes and associated classes to the XML test
	// List<XmlClass> xmlClasses = new ArrayList<>();
	// for (TestNode testNode : testNodes) {
	// for (String className : testNode.classNames) {
	// XmlClass xmlClass = new XmlClass(strTestcaseRelativePath + className);
	// //
	// // if (!xmlClass.toString().contains(strTestcaseRelativePath)) {
	// // xmlClasses.add(Class.forName(strTestcaseRelativePath +
	// // xmlClass));
	// // } else {
	// // xmlClasses.add(Class.forName(xmlClass));
	// // }
	//
	// xmlClasses.add(xmlClass);
	// }
	// }
	// xmlTest.setXmlClasses(xmlClasses);
	//
	// // Perform the TestNG execution with the updated XML
	// TestNG testNG = new TestNG();
	// TestListenerAdapter listener = new TestListenerAdapter();
	// testNG.addListener(listener);
	// testNG.setXmlSuites(Collections.singletonList(xmlSuite));
	// testNG.run();
	// }

	@PostMapping("/testNGTreeViewPart")
	public String showTreeView(@RequestParam("testngXml") String testngXml,
			@RequestParam("selectedEnv") String selectedEnv, Model model) {
		// List<String> classNames = parseTestNGXml(testngXml);
		// model.addAttribute("classNames", classNames);

		List<TestNode> testNGSuite = parseTestNGXML(testngXml, selectedEnv);
		System.out.println("testNGSuite size -----------> "+ testNGSuite.size());
		model.addAttribute("testNGSuite", testNGSuite);
		model.addAttribute("selectedEnv", selectedEnv);
        System.out.println("model --------------> "+model);
		return "testNGTreeView";
	}

	@PostMapping("/treeview1")
	public String showTreeView1(@RequestParam("testngXml") String testngXml, Model model) {
		List<String> classNames = parseTestNGXml(testngXml);
		model.addAttribute("classNames", classNames);
		return "treeview";
	}

	public String configureEnviroment(String strENV) {
		String finalEnvironment = "testng_USA_JSP.xml";

		System.out.println("Setting... Environment for =>" + strENV);

		if (strENV.equalsIgnoreCase("UAT_USA")) {
			System.out.println("Its UAT 'USA ENV'=>" + strENV);
			finalEnvironment = testngConfiguatusaPath;

		} else if (strENV.equalsIgnoreCase("UAT_CANADA")) {
			System.out.println("Its UAT 'CANADA ENV'=>" + strENV);
			finalEnvironment = testngConfiguatcanadaPath;

		} else if (strENV.equalsIgnoreCase("QA_USA")) {
			System.out.println("Its QA 'USA ENV'=>" + strENV);
			finalEnvironment = testngConfigqausaPath;

		} else if (strENV.equalsIgnoreCase("QA_CANADA")) {
			System.out.println("Its QA 'CANADA ENV'=>" + strENV);
			finalEnvironment = testngConfigqacanadaPath;
		} else {
			System.out.println("No Environment Selected '=>" + strENV);
		}
		// List<String> classNames = parseTestNGXml(testngXml);
		// model.addAttribute("classNames", classNames);
		return finalEnvironment;
	}

	private List<TestNode> parseTestNGXML(String xmlFilePath, String strENV) {
		List<TestNode> testNGSuite = new ArrayList<>();

		try {

			xmlFilePath = testngConfigPath;

			xmlFilePath = configureEnviroment(strENV);

			File file = new File(xmlFilePath);

			DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
			Document doc = dBuilder.parse(file);

			doc.getDocumentElement().normalize();

			NodeList testNodes = doc.getElementsByTagName("test");
			for (int i = 0; i < testNodes.getLength(); i++) {
				Element testElement = (Element) testNodes.item(i);
				String testName = testElement.getAttribute("name");

				NodeList classNodes = testElement.getElementsByTagName("class");
				List<String> classNames = new ArrayList<>();
				for (int j = 0; j < classNodes.getLength(); j++) {
					Element classElement = (Element) classNodes.item(j);
					String className = classElement.getAttribute("name");
					classNames.add(className);
				}

				List<String> testMethodsTemp = new ArrayList<>();

				// String[] testMethodsTemp = new String[classNames.size()];

				for (int k = 0; k < classNames.size(); k++) {
					String methodName = classNames.get(k);
					int dotIndex = methodName.lastIndexOf(".");
					if (dotIndex != -1 && dotIndex < methodName.length() - 1) {
						testMethodsTemp.add(methodName.substring(dotIndex + 1));
					} else {
						testMethodsTemp.add(methodName);
					}
				}

				TestNode testNode = new TestNode(testName, testMethodsTemp);
				// TestNode testNode = new TestNode(testName, classNames);
				testNGSuite.add(testNode);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return testNGSuite;
	}

	private List<String> parseTestNGXml(String testngXml) {
		List<String> classNames = new ArrayList<>();
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document document = builder.parse(new InputSource(new StringReader(testngXml)));

			Element root = document.getDocumentElement();
			NodeList testNodes = root.getElementsByTagName("test");

			List<TestCase> testCases = new ArrayList<>();

			for (int i = 0; i < testNodes.getLength(); i++) {
				Node testNode = testNodes.item(i);
				if (testNode.getNodeType() == Node.ELEMENT_NODE) {
					Element testElement = (Element) testNode;
					String testName = testElement.getAttribute("name");
					NodeList classNodes = testElement.getElementsByTagName("class");

					// List<String> classNames = new ArrayList<>();

					for (int j = 0; j < classNodes.getLength(); j++) {
						Node classNode = classNodes.item(j);
						if (classNode.getNodeType() == Node.ELEMENT_NODE) {
							Element classElement = (Element) classNode;
							String className = classElement.getAttribute("name");
							classNames.add(className);
						}
					}

					TestCase testCase = new TestCase(testName, classNames);
					testCases.add(testCase);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return classNames;
	}

	private String convertResultsToString(List<ITestResult> results) {
		// Convert the results to a string
		StringBuilder sb = new StringBuilder();

		for (ITestResult result : results) {
			sb.append(" ").append(result.getName()).append(":::::").append("|>> <B>  Result:==> ")
					.append(result.isSuccess() ? "PASSED" : "FAILED").append("<B> <br>");
			if (!result.isSuccess()) {
				sb.append("<p>Failure message: ").append(result.getThrowable().getMessage()).append("</p>");
			}
		}
		return sb.toString();
	}

	private List<String> parseTestNGXml12(String testngXml) {
		List<String> classNames = new ArrayList<>();
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document document = builder.parse(new InputSource(new StringReader(testngXml)));

			NodeList classNodes = document.getElementsByTagName("class");
			for (int i = 0; i < classNodes.getLength(); i++) {
				Node classNode = classNodes.item(i);
				if (classNode.getNodeType() == Node.ELEMENT_NODE) {
					Element classElement = (Element) classNode;
					String className = classElement.getAttribute("name");
					classNames.add(className);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return classNames;
	}

	public class TestNode {
		private String testName;
		private List<String> classNames;

		public TestNode(String testName, List<String> classNames) {
			this.testName = testName;
			this.classNames = classNames;
		}

		public TestNode(String testName2, String[] testMethodsTemp) {
			
		}

		public String getTestName() {
			return testName;
		}

		public void setTestName(String testName) {
			this.testName = testName;
		}

		public List<String> getClassNames() {
			return classNames;
		}

		public void setClassNames(List<String> classNames) {
			this.classNames = classNames;
		}
	}
}