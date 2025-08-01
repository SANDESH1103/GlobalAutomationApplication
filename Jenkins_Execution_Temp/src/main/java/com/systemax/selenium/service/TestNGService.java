package com.systemax.selenium.service;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

//import org.junit.internal.runners.TestClass;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.testng.TestNG;
import org.testng.xml.SuiteXmlParser;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;
import org.xml.sax.SAXException;

import bsh.Parser;

//import org.testng.reporters.TestNGParser;


//import org.testng.*;



@SuppressWarnings("unused")
@Service
public class TestNGService {
	
	@Value("${testng.config.path}")
	private String testngConfigPath;
	
	@Value("${testng.config.path.fromJar}")
	private String testngConfigPathfromJar;
	
	
//	 @Bean
//	    public DocumentBuilder documentBuilder() throws ParserConfigurationException {
//	        return DocumentBuilderFactory.newInstance().newDocumentBuilder();
//	    }
	
	 public List<String> getTestNames() throws ClassNotFoundException, InstantiationException, IllegalAccessException, IOException {
		   List<XmlSuite> suites = parseTestNGXML2();
		 //       List<XmlSuite> suites = parseTestNGXML_FromJar();

		//  List<XmlSuite> suites = parseTestNGXML_FromJar2();
	        
	        List<String> testNames = new ArrayList<>();
	        for (XmlSuite suite : suites) {
	            List<XmlTest> tests = suite.getTests();
	            for (XmlTest test : tests) {
	                testNames.add(test.getName());
	            }
	        }
	        return testNames;
	    }

	    public List<String> getClassesForTest(String testName)  {
	        List<XmlSuite> suites = parseTestNGXML2();
	        for (XmlSuite suite : suites) {
	            List<XmlTest> tests = suite.getTests();
	            for (XmlTest test : tests) {
	                if (testName.equals(test.getName())) {
	                    List<XmlClass> classes = test.getClasses();
	                    List<String> classNames = new ArrayList<>();
	                    for (XmlClass clazz : classes) {
	                        classNames.add(clazz.getName());
	                    }
	                    return classNames;
	                }
	            }
	        }
	        return Collections.emptyList();
	    }

	    @SuppressWarnings({ "unchecked", "unused" })
		private List<XmlSuite> parseTestNGXML3()  {
	    	
//	    	SuiteXmlParser parser = new SuiteXmlParser();
//	        try {
//	            XmlSuite xmlSuite = parser.parse(testngConfigPath);
//	            // do something with the parsed XmlSuite object
//	        } catch (Exception e) {
//	            // handle the exception
//	        }	        
//            SAXParserFactory saxParserFactory = SAXParserFactory.newInstance();
//            @SuppressWarnings("unused")
//			SAXParser saxParser = saxParserFactory.newSAXParser();
	        String xml = "testng_JSP.xml";
	        InputStream stream = new ByteArrayInputStream(xml.getBytes());
	        boolean validate = true; // or false, depending on your needs

	        SuiteXmlParser parser2 = new SuiteXmlParser();
	         return (List<XmlSuite>) parser2.parse(testngConfigPath, stream, validate);
	    	
	        
//	            SAXParserFactory saxParserFactory = SAXParserFactory.newInstance();
//	            SAXParser saxParser = saxParserFactory.newSAXParser();
//	            //TestNGParser parser = new TestNGParser();
//	            File file = new File(testngConfigPath);
//	            return parser.parseToList(new FileInputStream(file));
	            
	         
	    }
	    
	    private List<XmlSuite> parseTestNGXML2() {
	    	
            TestNGParser parser = new TestNGParser(testngConfigPath);  
            
	        try {
	        	SAXParserFactory saxParserFactory = SAXParserFactory.newInstance();
	            SAXParser saxParser = saxParserFactory.newSAXParser();	           
	            File file = new File(testngConfigPath);
	            parser.parseToList();
	           
	        }catch (Exception ex){
	        	System.out.println("message" + ex.getMessage());
	        }
	        return parser.parseToList();
	    }
	    
	    private List<XmlSuite> parseTestNGXML_FromJar2() throws IOException {
	    	 System.out.println("testngConfigPathfromJar=> " + testngConfigPathfromJar);	    	 
	    	 
	    	 String jarFilePath = "path/to/selenium-tests.jar";
	         jarFilePath = "MSWEBSELENIUM.jar";

	         // Create a new JarFile object
	         JarFile jarFile = new JarFile(jarFilePath);

	         // Get the TestNG XML file from the JAR file
	         JarEntry testngXmlEntry = jarFile.getJarEntry(testngConfigPathfromJar);  
	         InputStream inputStream1 = jarFile.getInputStream(testngXmlEntry);
	         
	        //TestNGParser parser1 = new TestNGParser(testngXmlEntry);
	        
	        // TestNGParser parser1 = new TestNGParser(testngConfigPathfromJar);
//	         XmlSuite xmlSuite = (XmlSuite) new Parser(inputStream1).parse();
	         
	        // XmlSuite xmlSuite = (XmlSuite) new Parser(inputStream1).parse();
	         
	        // List<XmlSuite> xmlSuites = new Parser(inputStream1).parseToList();
	         
	        // parser1.getXmlSuite(xmlSuite);
	         

	         // Create a TestNG object
	         TestNG testng1 = new TestNG();

	         // Create a list of String objects to hold the TestNG XML file path
	         List<String> suiteFiles = new ArrayList<>();

	         // Add the TestNG XML file path to the list
	         suiteFiles.add(inputStream1.toString());

	         // Set the list of TestNG XML files to be used
	         testng1.setTestSuites(suiteFiles);

	         // Run the TestNG tests
	         //testng1.run();
	         jarFile.close();
	    	 
	    	
            TestNGParser parser = new TestNGParser(testngConfigPathfromJar);            
	        try {
	        	SAXParserFactory saxParserFactory = SAXParserFactory.newInstance();
	            SAXParser saxParser = saxParserFactory.newSAXParser();	           
	            File file = new File(testngConfigPathfromJar);
	           
	        }catch (Exception ex){
	        	System.out.println("message" + ex.getMessage());
	        }
	        return parser.parseToList();
	         
	         //return testng1;
	    }
	    
	    
 @SuppressWarnings("unused")
private List<XmlSuite> parseTestNGXML_FromJar() throws ClassNotFoundException, InstantiationException, IllegalAccessException, IOException, ParserConfigurationException, SAXException {
	 
	 
	 System.out.println("testngConfigPathfromJar=> " + testngConfigPathfromJar);	 
	 
	// System.setProperty("webdriver.chrome.driver", "path/to/chromedriver.exe");
     // Create a new instance of the Chrome driver
    // WebDriver driver = new ChromeDriver();

     // Get the path to the JAR file
    
	 
	 ///////====================================
	 File seleniumJar = new File("/MSWEBSELENIUM.jar");
     File testNgXml = new File("/"+testngConfigPathfromJar);

     // Create a URLClassLoader to load the jar file
     URL url = seleniumJar.toURI().toURL();
     URL[] urls = new URL[]{url};
     ClassLoader classLoader = new URLClassLoader(urls);

     // Load the TestNG class from the jar file
     Class<?> testngClass = classLoader.loadClass("org.testng.TestNG");

     // Use the TestNG class to run the tests defined in the XML file
     TestNG testng = (TestNG) testngClass.newInstance();
     XmlSuite suite = new XmlSuite();
     suite.setFileName(testNgXml.getAbsolutePath());
     List<XmlSuite> suites = new ArrayList<>();
     suites.add(suite);
     testng.setXmlSuites(suites);
 
	 InputStream inputStream = getClass().getClassLoader().getResourceAsStream(testngConfigPathfromJar);
	    	
            TestNGParser parser = new TestNGParser(testngConfigPathfromJar);
             try {
	        	SAXParserFactory saxParserFactory = SAXParserFactory.newInstance();
	            SAXParser saxParser = saxParserFactory.newSAXParser();	           
	            File file = new File(testngConfigPath);
	           
	        }catch (Exception ex){
	        	System.out.println("meesage" + ex.getMessage());
	        }
	        return parser.parseToList();
	    }
	    
	    
}
