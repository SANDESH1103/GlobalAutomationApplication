package com.systemax.selenium.testcases;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.HomePageAction;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class ClearancePage_SelectedCategoryPLPPagination_TestCase extends BaseClass {

	static BrowserLaunch obBrowserLaunch = new BrowserLaunch();

	/** The s test case name. */
	public String sTestCaseName;

	@Test
	public void ClearancePage_SelectedCategoryPLPPagination() throws Throwable {
		try {

			Reporter.log("Step 1: The Browser launched");
			obBrowserLaunch.Launch();

			Reporter.log("Step2: The sign in action perforemd successfully");

			sTestCaseName = Utils.getTestCaseName(this.toString());

			HomePageAction.verifyClearancePageSelectedCategoryPLPPagination();

			Reporter.log("The compare two items test case is passed");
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
	public void tearDownClearancePage_SelectedCategoryPLPPagination_TestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}

}
