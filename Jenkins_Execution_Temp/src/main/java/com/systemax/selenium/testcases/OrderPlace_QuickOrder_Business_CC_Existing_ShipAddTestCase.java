package com.systemax.selenium.testcases;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.QuickOrderAction;
import com.systemax.selenium.constants.ConstantCreateAccounts;
import com.systemax.selenium.constants.ConstantQuickOrder;
import com.systemax.selenium.constants.ConstantVerifyAddToCartFunctionality;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class OrderPlace_QuickOrder_Business_CC_Existing_ShipAddTestCase extends BaseClass {
	//// public WebDriver driver;

	/** The s test case name. */
	private String sTestCaseName;

	/** The i test case row. */
	public int iTestCaseRow;

	/** The Browser index. */

	/** The File main excel. */
	public String TestData2;
	BrowserLaunch oBrowserLaunch = new BrowserLaunch();

	@SuppressWarnings("unused")
	@Test
	public void OrderPlace_QuickOrder_Business_CC_Existing_ShipAdd() throws Throwable {
		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched");
			oBrowserLaunch.Launch();

			TestData2 = PropertyLoader.getInstance().getProperty("FileName");
			Reporter.log("the File TestData2 is read" + TestData2);

			System.out.println("The File Path and name of the file is" + TestData2);

			ExcelUtils.setExcelFile(TestData2, "QuickOrderPlacement");

			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName,
					ConstantVerifyAddToCartFunctionality.Col_TestCaseName);

			System.out.println("testcase row is=" + iTestCaseRow);
			String strTestcaseType = "";
			String strTestCase = "";
			String strCustomerType = "";
			String intQty = "";
			while (iTestCaseRow >= 1) {
				System.out.println("iTestCaseRow=>" + iTestCaseRow);
				strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantCreateAccounts.Col_TestCaseName);
				strCustomerType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_CustomerType);
				strTestcaseType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_TestCaseType);
				intQty = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_QTY);

				if (strTestCase.contains(sTestCaseName)) {
					System.out.println("CustomerType=> " + strCustomerType);
					Reporter.log("CustomerType=> " + strCustomerType);

					QuickOrderAction.quickOrderWithCreditCard(iTestCaseRow);
					Reporter.log("The " + sTestCaseName + " passed successfully");
					break;

				}
				iTestCaseRow--;
			}

		} catch (

		Throwable e) {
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
	public void tearDownOrderPlace_QuickOrder_Business_CC_Existing_ShipAddTestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}

}
