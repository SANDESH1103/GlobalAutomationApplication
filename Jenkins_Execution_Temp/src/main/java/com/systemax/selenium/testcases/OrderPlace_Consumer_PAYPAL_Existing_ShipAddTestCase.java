package com.systemax.selenium.testcases;

import org.testng.Reporter;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.LoginAtCheckOutAction;
import com.systemax.selenium.constants.ConstantLoginAtCheckout_N24;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class OrderPlace_Consumer_PAYPAL_Existing_ShipAddTestCase extends BaseClass {

	/** The driver. */
	//// public WebDriver driver;

	/** The s test case name1. */
	public String sTestCaseName;

	/** The i test case row3. */
	private int iTestCaseRow;

	/** The objBrowserLaunch. */
	BrowserLaunch objBrowserLaunch = new BrowserLaunch();

	@Test
	public void OrderPlace_Consumer_PAYPAL_Existing_ShipAdd() throws Throwable {
		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched");
			objBrowserLaunch.Launch();

			CommonMethods.skipTestCaseAs_USAOnly();

			String FileName = PropertyLoader.getInstance().getProperty("FileName");
			Log.debug("The File Path and name of the file is" + FileName);
			ExcelUtils.setExcelFile(FileName, "LoginAtCheckout_N24");
			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			Log.debug(("iTesrCaseRow1=" + iTestCaseRow));

			while (iTestCaseRow >= 1) {
				String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);

				if (sTestCaseName.toLowerCase().contains(strTestCase.toLowerCase())) {
					System.out.println("The strTestCaseType is " + strTestCase);
					Reporter.log("The strTestCaseType is " + strTestCase);
					LoginAtCheckOutAction.placeOrder_NS24V2(iTestCaseRow);
					Reporter.log("The " + sTestCaseName + " passed successfully");
					break;
				}

				iTestCaseRow--;
				// System.out.println("ItestCaseRow= " + iTestCaseRow);
			}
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
	public void tearDownOrderPlace_Consumer_PAYPAL_Existing_ShipAddTestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}

}
