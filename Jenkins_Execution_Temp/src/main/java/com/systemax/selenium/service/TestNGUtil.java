package com.systemax.selenium.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.testng.TestNG;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;

public class TestNGUtil {
    
//    public static List<String> getAllTestNames() {
//        List<String> testNames = new ArrayList<>();
//        
//        // Create a TestNG suite
//        XmlSuite suite = new XmlSuite();
//        suite.setName("AllTests");
//        
//        // Create a TestNG test for each class
//        for (Class<?> clazz : getAllTestClasses()) {
//            XmlTest test = new XmlTest(suite);
//            test.setName(clazz.getName());
//            test.addXmlClass(new XmlClass(clazz));
//        }
//        
//        // Run the TestNG suite to get all the test names
//        TestNG tng = new TestNG();
//        tng.setXmlSuites(Collections.singletonList(suite));
//        tng.setOutputDirectory("test-output");
//        tng.run();
//        
//        // Add all the test names to the list
//        for (XmlTest xmlTest : tng.getPassedTests()) {
//            testNames.add(xmlTest.getName());
//        }
//        
//        return testNames;
//    }
//    
//    public static List<Class<?>> getAllTestClasses() {
//        List<Class<?>> testClasses = new ArrayList<>();
//        
//        // Add all the test classes to the list
//        testClasses.add(LoginTest.class);
//        testClasses.add(RegisterTest.class);
//        testClasses.add(LogoutTest.class);
//        
//        return testClasses;
//    }

}
