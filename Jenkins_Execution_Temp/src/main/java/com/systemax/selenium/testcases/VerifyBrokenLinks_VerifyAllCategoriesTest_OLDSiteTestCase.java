package com.systemax.selenium.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.AllCategoriesAction;
import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.constants.ConstantQuickOrder;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class VerifyBrokenLinks_VerifyAllCategoriesTest_OLDSiteTestCase extends BaseClass{



	/** The s test case name. */
	private String sTestCaseName;

	/** The i test case row. */
	public int iTestCaseRow;

	/** The Browser index. */

	/** The File main excel. */
	public String TestData2;
	BrowserLaunch oBrowserLaunch = new BrowserLaunch();

	@Test
	public void VerifyBrokenLink() throws Throwable {
		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched");
			oBrowserLaunch.Launch();
			//AllCategoriesAction allCategoriesAction=new AllCategoriesAction(driver);

			// CommonMethods.printTestCaseName(sTestCaseName);
			AllCategoriesAction.picGroup_ProductSearch_ShopCategories(1);
			// for old Site
			// allCategoriespage.picGroup_ProductSearch_ShopCategories_OLD(1);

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
	public void tearDownVerifyBrokenLinks_VerifyAllCategoriesTest_OLDSiteTestCase() {
		WebDrFactory.quitDriver();
		
			Reporter.log("The Browsers(s) has been closed successfully");
		
	}

}
