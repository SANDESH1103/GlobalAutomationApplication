package com.systemax.selenium.testcases;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.HomePageAction;
import com.systemax.selenium.constants.ConstantNewsletterSubscription;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class HomePage_StaticNewsletter_WithoutEmailId_Subscribe_NonLoggedInUserTestCase extends BaseClass {

	public String sTestCaseName;

	/** The test case row. */
	private int iTestCaseRow;

	/** The objBrowserLaunch. */
	BrowserLaunch objBrowserLaunch = new BrowserLaunch();

	@Test
	public void HomePage_StaticNewsletter_WithoutEmailId_Subscribe_NonLoggedInUser() throws Throwable {
		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched 1");
			objBrowserLaunch.Launch();

			String FileName = PropertyLoader.getInstance().getProperty("FileName");
			Log.debug("The File Path and name of the file is" + FileName);
			ExcelUtils.setExcelFile(FileName, "NewsLetterSubscription");
			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantNewsletterSubscription.Col_TestCaseName);

			Log.debug(("iTesrCaseRow1=" + iTestCaseRow));

			while (iTestCaseRow >= 1) {
				String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
						ConstantNewsletterSubscription.Col_TestCaseName);

				if (sTestCaseName.toLowerCase().equalsIgnoreCase(strTestCase.toLowerCase())) {
					System.out.println("The strTestCaseType is " + strTestCase);

					HomePageAction.verifyStaticNewsLetterWithoutEmailIdValidations(iTestCaseRow);
					Reporter.log("The " + sTestCaseName + " passed successfully");

					break;
				}
				iTestCaseRow--;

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
	public void tearDownHomePage_StaticNewsletter_WithoutEmailId_Subscribe_NonLoggedInUserTestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}
}
