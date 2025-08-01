package com.systemax.selenium.testcases;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.AddToCartFunctionalityAction;
import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.constants.ConstantViewCartFunctionality_N24;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class AddToCartTestCase extends BaseClass {

	BrowserLaunch oBrowserLaunch = new BrowserLaunch();
	// BrowserSignIn obSignIn = new BrowserSignIn();
	public String sTestCaseName;

	/** The i test case row. */
	private int iTestCaseRow;

	@Test
	public void AddToCart() throws Throwable {
		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched");
			oBrowserLaunch.Launch();

			String FileName = PropertyLoader.getInstance().getProperty("FileName");
			Log.debug("The File Path and name of the file is" + FileName);
			ExcelUtils.setExcelFile(FileName, "ViewCartFunctionality_N24");
			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantViewCartFunctionality_N24.Col_TestCaseName);

			Log.debug(("iTesrCaseRow1=" + iTestCaseRow));

			while (iTestCaseRow >= 1) {
				String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_TestCaseName);

				if (sTestCaseName.toLowerCase().contains(strTestCase.toLowerCase())) {
					System.out.println("The strTestCaseType is " + strTestCase);
					Reporter.log("The strTestCaseType is " + strTestCase);
					AddToCartFunctionalityAction.addToCartFuncationality_N24(iTestCaseRow);
					Reporter.log(sTestCaseName + " Successfuly Passed");
					break;

				}
				iTestCaseRow--;

			}
		} catch (Throwable e) {
			// TODO Auto-generated catch block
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
	public void tearDownAddToCartTestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}
}
