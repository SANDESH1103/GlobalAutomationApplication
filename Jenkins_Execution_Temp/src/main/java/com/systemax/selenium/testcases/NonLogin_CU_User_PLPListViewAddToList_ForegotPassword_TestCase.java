package com.systemax.selenium.testcases;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.PLPProductListingAction;
import com.systemax.selenium.constants.ConstantProductListingPage;
import com.systemax.selenium.constants.ConstantQuickOrder;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class NonLogin_CU_User_PLPListViewAddToList_ForegotPassword_TestCase extends BaseClass {

	// public WebDriver driver;

	/** The s test case name. */
	private String sTestCaseName;

	/** The i test case row. */
	public int iTestCaseRow;

	/** The Browser index. */

	/** The File main excel. */
	public String TestData2;
	/** The objBrowserLaunch. */
	BrowserLaunch objBrowserLaunch = new BrowserLaunch();

	@Test
	public void NonLogin_CU_User_PLPListViewAddToList_ForegotPassword() throws Throwable {
		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched");
			objBrowserLaunch.Launch();

			TestData2 = PropertyLoader.getInstance().getProperty("FileName");
			Reporter.log("the File TestData2 is read" + TestData2);

			System.out.println("The File Path and name of the file is" + TestData2);

			ExcelUtils.setExcelFile(TestData2, "ProductListingPage");

			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantProductListingPage.Col_TestCaseName);

			System.out.println("testcase row is=" + iTestCaseRow);

			while (iTestCaseRow >= 1) {
				String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_TestCaseName);

				if (sTestCaseName.toLowerCase().equalsIgnoreCase(strTestCase.toLowerCase())) {

					PLPProductListingAction
							.NonloginUserPLPListViewAddToListWishlistForgotPwdFunctionality(iTestCaseRow);
					Reporter.log("The " + sTestCaseName + " passed successfully");
					break;
				}
				iTestCaseRow--;

			}
		} catch (Throwable e) {
			// If in case you got any exception during the test, it will mark
			// your test as Fail in the test result sheet
			ExcelUtils.setCellData("Fail", iTestCaseRow, ConstantQuickOrder.Col_Result);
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
	public void tearDownNonLogin_CU_User_PLPListViewAddToList_ForegotPassword_TestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}
}
