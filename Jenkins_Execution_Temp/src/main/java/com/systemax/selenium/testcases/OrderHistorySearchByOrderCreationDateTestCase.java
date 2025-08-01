package com.systemax.selenium.testcases;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.OrderHistorySearchAction;
import com.systemax.selenium.constants.ConstantOrderHistorySearch;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class OrderHistorySearchByOrderCreationDateTestCase extends BaseClass {

	/** The s test case name. */
	private String sTestCaseName;

	/** The i test case row. */
	private int iTestCaseRow;

	BrowserLaunch objBrowserLaunch = new BrowserLaunch();

	@Test
	public void OrderHistorySearchByOrderCreationDate() throws Throwable {
		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());
			Reporter.log("Step 1: The Browser is launched");

			objBrowserLaunch.Launch();

			OrderHistorySearchAction.orderHistorySelectOrderCreationDate_N24("OrderHistorySearch_Date_N24",
					sTestCaseName);
			Reporter.log("The " + sTestCaseName + " passed successfully");
		} catch (Throwable e) {
			// If in case you got any exception during the test, it will mark
			// your test as Fail in the test result sheet
			ExcelUtils.setCellData("Fail", iTestCaseRow, ConstantOrderHistorySearch.Col_Result);
			// If the exception is in between the test, bcoz of any element not
			// found or anything, this will take a screen shot
			Utils.takeScreenshot(getInstance().getDriver(), sTestCaseName);
			// This will print the error log message
			Log.error(e.getMessage());
			// Again throwing the exception to fail the test completely in the
			// TestNG results
			throw (e);
		}
	}

	@AfterClass
	public void tearDownOrderHistorySearchByOrderCreationDateTestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}
}
