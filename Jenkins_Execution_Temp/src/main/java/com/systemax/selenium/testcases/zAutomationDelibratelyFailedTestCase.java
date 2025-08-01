package com.systemax.selenium.testcases;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

import bsh.util.Util;

public class zAutomationDelibratelyFailedTestCase extends BaseClass {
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
	public void zAutomationDelibratelyFailed() throws Throwable {
		try {

			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched");
			oBrowserLaunch.Launch();

			System.out.println("This TC for delibratly failing automation Start");
			Reporter.log("This TC for delibratly failing automation Start");

			int a = 0, b = 0, c = 0;
			c = a / b;

			System.out.println("This TC for delibratly failing automation end ");
			Reporter.log("This TC for delibratly failing automation End");
		} catch (Throwable e) {
			Utils.takeScreenshot(getInstance().getDriver(), sTestCaseName);
			Log.error(e.getMessage());
			// Again throwing the exception to fail the test completely in the
			// TestNG results
			throw (e);
		}

	}

	@AfterClass
	public void tearDownzAutomationDelibratelyFailedTestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}
}
