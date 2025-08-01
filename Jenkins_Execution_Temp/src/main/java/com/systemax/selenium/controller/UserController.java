package com.systemax.selenium.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
//import javax.xml.parsers.*;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.testng.TestNG;
import org.testng.collections.Lists;
import org.w3c.dom.Document;
import org.w3c.dom.*;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;
//import org.xml.sax.*;

import com.systemax.selenium.model.User;
import com.systemax.selenium.service.RamService;

@Controller
public class UserController {

	@Autowired
	private RamService ramService;

	@Value("${testng.config.path}")
	private String testngConfigPath;

	@Bean(name = "userControllerDocumentBuilder")
	public DocumentBuilder documentBuilder() throws ParserConfigurationException {
		return DocumentBuilderFactory.newInstance().newDocumentBuilder();
	}

	@RequestMapping(value = "/user", method = RequestMethod.GET)
	public ModelAndView user() {
		User user = new User();
		user.setFavoriteFrameworks((new String[] { "Spring MVC", "Struts 2" }));
		user.setGender("M");
		ModelAndView modelAndView = new ModelAndView("user", "command", user);
		return modelAndView;
	}

	@RequestMapping(value = "/addUser", method = RequestMethod.POST)
	public String addUser(@ModelAttribute("SpringWeb") User user, ModelMap model,
			@RequestParam("testClassNames") String testClassNames) {

		System.out.println("testClassNames=> " + testClassNames);
		TestNG testng = new TestNG();
		List<String> suites = Lists.newArrayList();
		suites.add("testng_JSP.xml");
		testng.setTestSuites(suites);
		// testng.setTestClasses(new Class[] { getClassByName(className) });
		testng.run();

		model.addAttribute("username", user.getUsername());
		model.addAttribute("password", user.getPassword());
		model.addAttribute("address", user.getAddress());
		model.addAttribute("receivePaper", user.isReceivePaper());
		model.addAttribute("favoriteFrameworks", user.getFavoriteFrameworks());
		model.addAttribute("gender", user.getGender());
		model.addAttribute("favoriteNumber", user.getFavoriteNumber());
		model.addAttribute("country", user.getCountry());

		System.out.println("user.getTestClassNames()=> " + user.getTestClassNames());
		System.out.println("user.getTestCases()=> " + user.getTestCases());

		model.addAttribute("testClassNames", user.getTestClassNames());
		model.addAttribute("testCases", user.getTestCases());

		model.addAttribute("skills", user.getSkills());
		return "users";
	}

	@PostMapping("/execute")
	public String runTests(@RequestParam("testClassNames") String testClassNames)
			throws SAXException, IOException, ParserConfigurationException {
		System.out.println("testClassNames=> " + testClassNames);

		// XmlSuite xmlSuite = parseXmlSuite();
		// return xmlSuite.getTests().stream()
		// .map(test -> test.getXmlClasses().get(0).getName())
		// .toList();

		System.out.println("testngConfigPath=> " + testngConfigPath);
		Document document = documentBuilder().parse(testngConfigPath);
		// List<String> testNames = new ArrayList<>();

		Map<String, String> testNames = new HashMap<>();

		NodeList testNodes = document.getElementsByTagName("test");

		System.out.println("  testNodes.getLength()=> " + testNodes.getLength() + testNodes.toString());

		for (int i = 0; i < testNodes.getLength(); i++) {

			Element testElement = (Element) testNodes.item(i);
			String testName = testElement.getAttribute("name");
			System.out.println("testName=> " + testName);
			// testNames.add(testName,testName);
			testNames.put(testName, testName);
		}

		// XmlSuite suite = new XmlSuite();
		// suite.setName(testClassNames);
		// XmlTest test = new XmlTest(suite);
		// test.setName(testClassNames);
		// test.setXmlClasses(Collections.singletonList(createXmlClass(testClassNames)));
		// return suite;

		// WebDriver driver = new ChromeDriver();
		// // browser type and chromedrover.exe path as parameters
		// System.setProperty("webdriver.chrome.driver",
		// "C:\\SeleniumWebDrivers\\chromedriver.exe");
		// String url = " https://www.tutorialspoint.com/questions/index.php";
		// driver.get(url);

		// TestNG testng = new TestNG();
		// List<String> suites = Lists.newArrayList();
		// suites.add("testng_JSP.xml"); // A TestNG XML file that specifies the
		// test classes to be executed
		// testng.setTestSuites(suites);
		// // testng.setTestClasses(new Class[] { getClassByName(className) });
		// testng.run();
		return "redirect:/";
	}

	@ModelAttribute("webFrameworkList")
	public List<String> getWebFrameworkList() {
		List<String> webFrameworkList = new ArrayList<>();
		webFrameworkList.add("Spring MVC");
		webFrameworkList.add("Struts 1");
		webFrameworkList.add("Struts 2");
		webFrameworkList.add("Apache Wicket");
		return webFrameworkList;
	}

	@ModelAttribute("numbersList")
	public List<String> getNumbersList() {
		List<String> numbersList = new ArrayList<>();
		numbersList.add("1");
		numbersList.add("2");
		numbersList.add("3");
		numbersList.add("4");
		return numbersList;
	}

	@ModelAttribute("countryList")
	public Map<String, String> getCountryList() {
		Map<String, String> countryList = new HashMap<>();
		countryList.put("US", "United States");
		countryList.put("CH", "China");
		countryList.put("SG", "Singapore");
		countryList.put("MY", "Malaysia");
		return countryList;
	}


	@ModelAttribute("testClassNamesList")
	public Map<String, String> getTestClassNamesList() throws IOException, SAXException, ParserConfigurationException {
		Map<String, String> testClassNamesList = new HashMap<>();
		// List<String> testClassNames = ramService.getTestClassNames2();
		testClassNamesList = ramService.getTestClassNames3();
		// ModelAndView mav = new ModelAndView("Ram");
		// System.out.println("Pre assigned Mav => "+ mav);
		// mav.addObject("testClassNames", testClassNames);
		// System.out.println("Post assigned Mav => "+ mav);
		// return mav ;
		return testClassNamesList;
	}

	@ModelAttribute("testCasesList")
	public Map<String, String> getSkillsList() {
		Map<String, String> skillList = new HashMap<>();
		skillList.put(
				"com.systemax.automationExecutor.testcases.OrderPlace_Business_CC_ChangeFreight_Existing_ShipAddTestCase",
				"com.systemax.automationExecutor.testcases.OrderPlace_Business_CC_ChangeFreight_Existing_ShipAddTestCase");
		skillList.put("com.systemax.automationExecutor.testcases.ParagPuneJSPTestClass",
				"com.systemax.automationExecutor.testcases.ParagPuneJSPTestClass");
		// skillList.put("Apache Wicket", "Apache Wicket");
		// skillList.put("Struts", "Struts");
		return skillList;
	}

	@ModelAttribute("skillsList")
	public Map<String, String> testCasesList() {
		Map<String, String> testCasesList = new HashMap<>();
		testCasesList.put("tc1", "tc1");
		testCasesList.put("tc2", "tc2");
		testCasesList.put("tc3", "tc3");
		testCasesList.put("tc4", "tc4");
		return testCasesList;
	}

	@GetMapping("/finalRam1")
	public ModelAndView index() throws  IOException, SAXException, ParserConfigurationException {
		List<String> testClassNames = ramService.getTestClassNames2();

		ModelAndView mav = new ModelAndView("Ram");
		System.out.println("Pre assigned Mav => " + mav);
		mav.addObject("testClassNames", testClassNames);
		System.out.println("Post assigned Mav => " + mav);
		return mav;
	}
}