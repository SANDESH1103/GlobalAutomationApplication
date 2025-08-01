package com.systemax.selenium.controller;
// TestngController.java

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.systemax.selenium.service.TestNGService;

@Controller
public class TestngController2 {

	@Value("${testng.config.path}")
	private String testngConfigPath;

	@Autowired
	private TestNGService testNGService;

	public static class TestCase {
		private String name;
		private List<String> classNames;

		public TestCase(String name, List<String> classNames) {
			this.name = name;
			this.classNames = classNames;
		}

		public String getName() {
			return name;
		}

		public List<String> getClassNames() {
			return classNames;
		}
	}

	@GetMapping("/pandu")
	public ModelAndView index() {
		return new ModelAndView("indexpg");
	}

	@PostMapping("/executeTests")
	public ModelAndView executeTests(@RequestParam("selectedTests") List<String> selectedTests) {
		// Perform Selenium TestNG executions with the selected test cases
		// Add your Selenium execution logic here

		ModelAndView modelAndView = new ModelAndView("indexpg");
		modelAndView.addObject("message", "Selected test cases executed successfully!");
		return modelAndView;
	}

	@GetMapping("/displayTests")
	public ModelAndView displayTests() throws SAXException {
		try {
			File inputFile = new File(testngConfigPath);
			// Replace with the actual path to your TestNG XML file

			// try {
			// InputStream inputStream = new FileInputStream(testngConfigPath);
			// // Replace with the actual path to your TestNG XML file
			//
			// DocumentBuilderFactory factory =
			// DocumentBuilderFactory.newInstance();
			// DocumentBuilder builder = factory.newDocumentBuilder();
			// Document document = builder.parse(inputStream);
			//
			// // Verify that the document is not null
			// if (document != null) {
			// // Process the document as needed
			// System.out.println("Successfully parsed the XML document");
			// } else {
			// System.out.println("Failed to parse the XML document");
			// }
			//
			// inputStream.close();
			//
			// } catch (Exception e) {
			// System.out.println("Error occurred while parsing the XML file: "
			// + e.getMessage());
			// }

			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = null;
			try {
				builder = factory.newDocumentBuilder();
			} catch (ParserConfigurationException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			System.out.println("File Path: " + inputFile.getAbsolutePath());

			// Document document = builder.parse(new
			// ByteArrayInputStream(xmlData.getBytes()));

			Document document = builder.parse(inputFile);

			Element root = document.getDocumentElement();
			NodeList testNodes = root.getElementsByTagName("test");

			List<TestCase> testCases = new ArrayList<>();

			for (int i = 0; i < testNodes.getLength(); i++) {
				Node testNode = testNodes.item(i);
				if (testNode.getNodeType() == Node.ELEMENT_NODE) {
					Element testElement = (Element) testNode;
					String testName = testElement.getAttribute("name");
					NodeList classNodes = testElement.getElementsByTagName("class");

					List<String> classNames = new ArrayList<>();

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

			ModelAndView modelAndView = new ModelAndView("displayTests");
			modelAndView.addObject("testCases", testCases);
			return modelAndView;

		} catch ( IOException  e) {
			ModelAndView modelAndView = new ModelAndView("indexpg");
			modelAndView.addObject("error", "Error occurred while parsing the TestNG XML file.");
			return modelAndView;
		}
	}
}