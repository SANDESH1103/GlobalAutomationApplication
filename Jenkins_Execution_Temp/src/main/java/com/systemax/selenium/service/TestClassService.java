package com.systemax.selenium.service;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;



import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.testng.TestNG;
import org.testng.xml.Parser;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;


@Service
public class TestClassService {

	@Value("${testng.config.path}")
	private String testngConfigPath;

	private Map<String, List<String>> testClasses;

	public List<String> getTestClassNames() throws IOException {
		List<String> classNames = new ArrayList<>();
		// XmlSuite suite = new XmlSuite();

		// suite.setXmlName("testng.xml");
		// suite.setFileName("testng.xml");

		// System.out.println("testngConfigPath=> " + testngConfigPath);
		// suite.setFileName(testngConfigPath);

		// XmlTest test = new XmlTest(suite);
		// List<XmlClass> xmlClasses = test.getClasses();
		// for (XmlClass xmlClass : xmlClasses) {
		// classNames.add(xmlClass.getName());
		// }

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
}
