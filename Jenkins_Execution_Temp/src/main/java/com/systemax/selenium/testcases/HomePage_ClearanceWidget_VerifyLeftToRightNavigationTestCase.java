package com.systemax.selenium.testcases;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.HomePageAction;

import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class HomePage_ClearanceWidget_VerifyLeftToRightNavigationTestCase extends BaseClass {
	// public WebDriver driver;

	/** The s test case name. */
	private String sTestCaseName;

	/** The i test case row. */
	public int iTestCaseRow;

	/** The Browser index. */

	/** The File main excel. */
	public String TestData2;
	BrowserLaunch oBrowserLaunch = new BrowserLaunch();

	@Test
	public void ClearanceWidgetVerifyLeftToRightNavigation() throws Throwable {
		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched");

			oBrowserLaunch.Launch();

			String strLeftRightNavigationGridXpath = PropertyLoader.getInstance()
					.getProperty("HomePage.ClearanceWidgets.LeftRightNavigationGridXpath");
			String strLeftRightNavigationTileXpath = PropertyLoader.getInstance()
					.getProperty("HomePage.ClearanceWidgets.LeftRightNavigationTileXpath");
			String strRightArrowXpath = PropertyLoader.getInstance()
					.getProperty("HomePage.ClearanceWidgets.RightNavigationArrowXpath");
			String strLeftArrowXpath = PropertyLoader.getInstance()
					.getProperty("HomePage.ClearanceWidgets.LeftNavigationArrowXpath");

			HomePageAction.clearanceWidgetsCheckLeftRightNavigation(strLeftRightNavigationGridXpath,
					strLeftRightNavigationTileXpath, strRightArrowXpath, strLeftArrowXpath,
					"Home Page Clearance widget");
			Reporter.log("The " + sTestCaseName + " passed successfully");

		} catch (Throwable e) {
			// If the exception is in between the test, bcoz of any element not
			// found or anything, this will take a screen shot
			Utils.takeScreenshot(getInstance().getDriver(), sTestCaseName);
			// This will print the error log message
			Log.error(e.getMessage());
			// Again throwing the exception to fail the test completely in the
			// TestNG results
			Reporter.log("Exception is =>" + e.getMessage());
			throw (e);
		}
	}

	@AfterClass
	public void tearHomePage_ClearanceWidget_VerifyLeftToRightNavigationTestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}

}
