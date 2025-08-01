package com.systemax.selenium.testcases;


import org.testng.Reporter;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.LoginAtCheckOutAction;
import com.systemax.selenium.constants.ConstantLoginAtCheckout_N24;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class PriceContractTestCase extends BaseClass {
	// OrderPlace_VerifyPriceContractTestCase
	/** The driver. */

	/** The s test case name1. */
	public String sTestCaseName;

	/** The i test case row3. */
	private int iTestCaseRow;

	/** The objBrowserLaunch. */
	BrowserLaunch objBrowserLaunch = new BrowserLaunch();

	@Test
	public void OrderPlace_VerifyPriceContract() throws Throwable {

		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched");
			objBrowserLaunch.Launch();

			String FileName = PropertyLoader.getInstance().getProperty("FileName");
			Log.debug("The File Path and name of the file is" + FileName);
			ExcelUtils.setExcelFile(FileName, "OrderPlacement_N24");
			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantLoginAtCheckout_N24.Col_TestCaseName);

			Log.debug(("iTesrCaseRow1=" + iTestCaseRow));

			LoginAtCheckOutAction.contractPrice_N24(iTestCaseRow, sTestCaseName);

			Reporter.log("The " + sTestCaseName + " passed successfully");
		} catch (SkipException skipException) {
			Log.error(skipException.getMessage());
			throw (skipException);
		} catch (Throwable e) {
			// If in case you got any exception during the test, it will mark
			// your test as Fail in the test result sheet
			// ExcelUtils.setCellData("Fail", iTestCaseRow,
			// ConstantAccountCreation.Col_Result);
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
	public void tearDownOP_VerifyGoldContractTestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}

}
