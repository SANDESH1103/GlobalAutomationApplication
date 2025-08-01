package com.systemax.selenium.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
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

public class OrderPlace_BU_CC_AutoReorder_Verify_PDP_SubscriptionMsg_TestCase extends BaseClass {

	/** The test case name. */
	public String sTestCaseName;

	/** The test case row. */
	private int iTestCaseRow;

	/** The objBrowserLaunch. */
	BrowserLaunch objBrowserLaunch = new BrowserLaunch();

	@Test
	public void OrderPlace_BU_CC_AutoReorder_Verify_PDP_SubscriptionMsg() throws Throwable {
		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched");
			objBrowserLaunch.Launch();
			// LoginAtCheckOutAction loginAtCheckOutAction=new
			// LoginAtCheckOutAction(driver);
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
					LoginAtCheckOutAction.PlaceOrderWithValidatePDPAutoreorderSubscriptionMsg(iTestCaseRow);
					Reporter.log("The " + sTestCaseName + " passed successfully");

					break;
				}
				iTestCaseRow--;
				// System.out.println("ItestCaseRow= " + iTestCaseRow);
			}
		} catch (Throwable e) {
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
	public void tearDownOrderPlace_BU_CC_AutoReorder_Verify_PDP_SubscriptionMsg_TestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}
}
