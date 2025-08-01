package com.systemax.selenium.testcases;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.ViewCartAction;
import com.systemax.selenium.constants.ConstantViewCartFunctionality_N24;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class ViewCartSaveForlaterFunctionalityTestCase extends BaseClass {

	BrowserSignIn objBrowserSignin = new BrowserSignIn();
	public String sTestCaseName;

	/** The i test case row. */
	private int iTestCaseRow;

	/** The File main excel. */
	public String TestData2;

	@Test
	public void ViewCartSaveForlaterFunctionality() throws Throwable {
		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());
			objBrowserSignin.SignIn();

			Log.startTestCase(sTestCaseName);
			Reporter.log(sTestCaseName);

			TestData2 = PropertyLoader.getInstance().getProperty("FileName");
			Reporter.log("the File TestData2 is read" + TestData2);

			ExcelUtils.setExcelFile(TestData2, "ViewCartFunctionality_N24");
			// Reporter.log("The sheet name LTLproductDeatils has been set");
			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantViewCartFunctionality_N24.Col_TestCaseName);

			while (iTestCaseRow >= 1) {
				String testCaseName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_TestCaseName);

				if (sTestCaseName.contains(testCaseName)) {
					ViewCartAction.ViewCartSaveForlaterFunctionality_N24(iTestCaseRow);
					Reporter.log("The " + sTestCaseName + " passed successfully");
					break;
				}

				iTestCaseRow--;
			}

		} catch (Throwable e) {

			e.printStackTrace();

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
	public void tearDownViewCartSaveForlaterFunctionalityTestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}
}
