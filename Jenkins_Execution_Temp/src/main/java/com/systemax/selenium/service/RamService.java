package com.systemax.selenium.service;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.junit.internal.runners.TestClass;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;
import org.testng.TestNG;
import org.testng.xml.Parser;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

@Service
public class RamService {

	@Value("${testng.config.path}")
	private String testngConfigPath;

	@Bean(name = "ramServiceDocumentBuilder")
	public DocumentBuilder documentBuilder() throws ParserConfigurationException  {
		return DocumentBuilderFactory.newInstance().newDocumentBuilder();
	}

	private Map<String, List<String>> testClasses;

	// public List<String> getTestClassNames() {
	// List<String> classNames = new ArrayList<>();
	// XmlSuite suite = new XmlSuite();
	// // suite.setFileName("testng_JSP.xml");
	//
	// suite.setFileName(testngConfigPath);
	//
	// XmlTest test = new XmlTest(suite);
	// List<XmlClass> xmlClasses = test.getClasses();
	// for (XmlClass xmlClass : xmlClasses) {
	//
	// classNames.add(xmlClass.getName());
	// System.out.println(xmlClass.getName());
	// }
	// return classNames;
	// }

	public List<String> getTestClassNames() throws IOException {
		List<String> classNames = new ArrayList<>();

		try {
			testClasses = new LinkedHashMap<>();
			TestNG testng = new TestNG();
			XmlSuite suite = new XmlSuite();
			System.out.println("testngConfigPath=> " + testngConfigPath);

			Parser parser = new Parser(testngConfigPath);
			List<XmlSuite> suites = parser.parseToList();
			testng.setXmlSuites(Collections.singletonList(suite));

			if (suites != null && !suites.isEmpty()) {
				XmlSuite xmlSuite = suites.get(0);
				List<XmlTest> tests = xmlSuite.getTests();

				for (XmlTest test : tests) {
					String testName = test.getName();

					System.out.println("Module Name*****=> " + testName);

					testClasses.put(testName, new ArrayList<String>());
					// comboBox.addItem(testName);
					List<XmlClass> classes = test.getClasses();
					for (XmlClass clazz : classes) {
						testClasses.get(testName).add(clazz.getName());
						// testClasses.get(testName);
						// testClasses.get(clazz.getName());
					}
				}
			}
		} catch (MalformedURLException e) {
			System.out.println(e.getMessage());
		}

		return classNames;
	}

	public List<String> getTestClassNames2() throws IOException, SAXException, ParserConfigurationException {
		List<String> classNames = new ArrayList<>();

		// try {
		// testClasses = new LinkedHashMap<String, List<String>>();
		// TestNG testng = new TestNG();
		// XmlSuite suite = new XmlSuite();
		// System.out.println("testngConfigPath=> " + testngConfigPath);
		//
		// Parser parser = new Parser(testngConfigPath);
		// List<XmlSuite> suites = parser.parseToList();
		// testng.setXmlSuites(Collections.singletonList(suite));
		//
		// if (suites != null && !suites.isEmpty()) {
		// XmlSuite xmlSuite = suites.get(0);
		// List<XmlTest> tests = xmlSuite.getTests();
		//
		// for (XmlTest test : tests) {
		// String testName = test.getName();
		//
		// System.out.println("Module Name*****=> " + testName);
		//
		// testClasses.put(testName, new ArrayList<String>());
		// // comboBox.addItem(testName);
		// List<XmlClass> classes = test.getClasses();
		// for (XmlClass clazz : classes) {
		// testClasses.get(testName).add(clazz.getName());
		// // testClasses.get(testName);
		// // testClasses.get(clazz.getName());
		// }
		// }
		// }
		// } catch (MalformedURLException e) {
		// System.out.println(e.getMessage());
		// }
		//
		//
		// return classNames;
		// }

		System.out.println("testngConfigPath=> " + testngConfigPath);

		// Parser parser = new Parser(testngConfigPath);

		// Document document = documentBuilder().parse(new File("Bali.xml"));
		Document document = documentBuilder().parse(testngConfigPath);

		List<String> testNames = new ArrayList<>();
		NodeList testNodes = document.getElementsByTagName("test");
		for (int i = 0; i < testNodes.getLength(); i++) {
			Element testElement = (Element) testNodes.item(i);
			String testName = testElement.getAttribute("name");
			// System.out.println("testName=> " + testName);
			testNames.add(testName);
		}
		ModelAndView mav = new ModelAndView("ListingPage");

		System.out.println("Pre assigned Mav 420=> " + mav);
		mav.addObject("testNames", testNames);
		System.out.println("Post assigned Mav 420=> " + mav);

		return testNames;

	}

	public Map<String, String> getTestClassNames3() throws IOException, SAXException, ParserConfigurationException{
		List<String> classNames = new ArrayList<>();

		System.out.println("testngConfigPath=> " + testngConfigPath);
		Document document = documentBuilder().parse(testngConfigPath);
		// List<String> testNames = new ArrayList<>();

		Map<String, String> testNames = new HashMap<>();

		NodeList testNodes = document.getElementsByTagName("test");
		for (int i = 0; i < testNodes.getLength(); i++) {
			Element testElement = (Element) testNodes.item(i);
			String testName = testElement.getAttribute("name");
			// System.out.println("testName=> " + testName);
			// testNames.add(testName,testName);
			testNames.put(testName, testName);
		}
		ModelAndView mav = new ModelAndView("ListingPage");
		System.out.println("Pre assigned Mav => " + mav);
		mav.addObject("testNames", testNames);
		System.out.println("Post assigned Mav => " + mav);

		return testNames;

	}

	// public static void OpenBrowser (boolean viewInIncognito) throws IOException,
	// InterruptedException {

	// public static void main(String[] args) {
	//
	// WebDriver driver = (WebDriver) new ChromeDriver();
	// // browser type and chromedrover.exe path as parameters
	// System.setProperty("webdriver.chrome.driver","C:\\SeleniumWebDrivers\\chromedriver.exe)");
	// String url = " https://www.tutorialspoint.com/questions/index.php";
	// driver.get(url);
	// }

	// WebDriver driver = new ChromeDriver();
	// // browser type and chromedrover.exe path as parameters
	// System.setProperty("webdriver.chrome.driver",
	// "C:\\SeleniumWebDrivers\\chromedriver.exe");
	// String url = " https://www.tutorialspoint.com/questions/index.php";
	// driver.get(url);
	//
	//
	// ChromeDriver driver = new ChromeDriver();
	// // browser type and chromedrover.exe path as parameters
	// System.setProperty("webdriver.chrome.driver",
	// "C:\\SeleniumWebDrivers\\chromedriver.exe");
	// String url = " https://www.tutorialspoint.com/questions/index.php";
	//
	// driver.ge
	// driver.get(url);
	// return driver;
	//

	// }

	// @SuppressWarnings("deprecation")
	// public List<TestClassService> getTestClasses(String testName) {
	// TestNG testng = new TestNG();
	// testng.setTestJar(testngConfigPath);
	//
	// List<XmlSuite> suites = parser.parseToList();
	// testng.setTestSuites(suites);
	// testng.setXmlSuites(Collections.singletonList(createXmlSuite(testName)));
	// List<Class<?>> classes = testng.getRunner().getTestClasses();
	// return classes.stream().map(TestClass::new).collect(Collectors.toList());
	// }
	//
	// private XmlSuite createXmlSuite(String testName) {
	// XmlSuite suite = new XmlSuite();
	// suite.setName(testName);
	// XmlTest test = new XmlTest(suite);
	// test.setName(testName);
	// test.setXmlClasses(Collections.singletonList(createXmlClass(testName)));
	// return suite;
	// }
	//
	// private XmlClass createXmlClass(String testName) {
	// String className = "com.example.tests." + testName + "Test";
	// return new XmlClass(className);
	// }
	//
}
