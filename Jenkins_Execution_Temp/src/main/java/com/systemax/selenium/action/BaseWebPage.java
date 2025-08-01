/*#set( $symbol_pound = '#' )
#set( $symbol_dollar = '$' )
#set( $symbol_escape = '\' )
package ${groupId}.pages;
 */

package com.systemax.selenium.action;

import java.util.ArrayList;


import java.util.ResourceBundle;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.Reporter;

//import com.systemax.web.selenium.util.PropertyLoader;
//import com.systemax.web.selenium.util.SeleniumContext;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.WebDrFactory;

//import com.systemax.selenium.utility.SeleniumContext;

/*
 * Abstract class representation of a BaseWebPage in the UI. BaseWebPage object pattern
 * 
 * @author Sebastiano Armeli-Battana
 */
/**
 * The Class BaseWebPage.
 */
public  class BaseWebPage {
	private static ResourceBundle _prop = ResourceBundle.getBundle("application");
	protected static String baseUrl = _prop.getString("site.url");

	/** The driver. */
	  //WebDriver driver=WebDrFactory.getDriver();
	//WebDriver driver =WebDrFactory.getInstance().getDriver();
	/**
	 * The Constructor.
	 *
	 * @param driver
	 *            the driver
	 */
	public BaseWebPage() {
		//BaseWebPage.driver = driver;

		
	}

	/**
	 * Gets the web driver.
	 * 
	 * @return the web driver
	 */
//	public WebDriver getWebDriver() {
//		return driver;
//	}

	/**
	 * Gets the title.
	 * 
	 * @return the title
	 */
//	public String getTitle() {
//		return getWebDriver().getTitle();
//	}

	/*
	 * protected void color() { PrintWriter out = null; String text1 =
	 * "Failed at"; out.println("{font-size:85%;red solid;color: #ffffff}"
	 * +text1);
	 * 
	 * Font font = new Font("Serif", Font.BOLD, 15); text1.setColor("")
	 * 
	 * }
	 */

	public void logErrorToReporter() {

		try {
			StackTraceElement[] arr = Thread.currentThread().getStackTrace();
			if (arr.length >= 2) {
				String entireClassName = this.getClass().getName();
				String[] classNameArray = entireClassName.split("\\.");
				String className = classNameArray[classNameArray.length - 1];

				Reporter.log("Fail at baseclass:-" + this.getClass().getName() + " : " + arr[2].getMethodName());
				Reporter.log("Failed at baseclass:- " + className + " : " + arr[2].getMethodName() + "( )");
			}
		} catch (Exception e) {

			System.out.println("System.out.println_8");
			logErrorToReporter();

			Assert.fail();

		}

	}

	protected String getProperty(final String key) {
		return getProperty(key, "");
	}

	protected String getProperty(final String key, final String defaultValue) {
		return getProperty(key, defaultValue, null);
	}

	protected String getProperty(final String key, final String defaultValue, final String bundleName) {
		return PropertyLoader.getInstance().getProperty(key, defaultValue);
	}

	// THIS METHOD IS OVERRIDDEN BY ALL ITS CHILD PAGE CLASSES.
	/*
	 * public void initialize() { try {
	 * PropertyLoader.getInstance().load(getPropFileName()); } catch (Exception
	 * e) { e.printStackTrace(); } }
	 */

	// THIS METHOD IS OVERRIDDEN BY ALL ITS CHILD PAGE CLASSES.
	public void initialize() {
		try {
			ArrayList<String> propertyFiles = getPropertyFilesList();
			for (String eachPropertyFile : propertyFiles) {
				PropertyLoader.getInstance().load(eachPropertyFile);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Gets the prop file name.
	 * 
	 * @return the prop file name
	 */
	/*
	 * protected String getPropFileName() { return ""; }
	 */
	// ##########################

	protected ArrayList<String> getPropertyFilesList() {
		return null;
	}
}
