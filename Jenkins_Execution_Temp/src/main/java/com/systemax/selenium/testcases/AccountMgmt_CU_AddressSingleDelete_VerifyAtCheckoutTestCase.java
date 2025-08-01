package com.systemax.selenium.testcases;


import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.AccountManagementAction;
import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.constants.ConstantAccountManagement_N24;
import com.systemax.selenium.constants.ConstantQuickOrder;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class AccountMgmt_CU_AddressSingleDelete_VerifyAtCheckoutTestCase extends BaseClass{
	//public WebDriver driver;


	/** The s test case name. */
	private String sTestCaseName;

	/** The i test case row. */
	public int iTestCaseRow;

	/** The Browser index. */

	/** The File main excel. */
	public String TestData2;
	BrowserLaunch oBrowserLaunch = new BrowserLaunch();

	@Test
	public void AccountMgmt_CU_AddressSingleDelete_VerifyAtCheckout() throws Throwable {
		try {

			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched");
			oBrowserLaunch.Launch();
			
			// CommonMethods.getInstance().skipTestCaseAs_USAOnly(); commented as OPENED for
			// Canada too _Parag 10OCT23

			String FileName = PropertyLoader.getInstance().getProperty("FileName");
			Log.debug("The File Path and name of the file is" + FileName);
			ExcelUtils.setExcelFile(FileName, "AccountMgmt_N24");
			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantAccountManagement_N24.Col_TestCaseName);

			Log.debug(("iTesrCaseRow1=" + iTestCaseRow));

			while (iTestCaseRow >= 1) {
				String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
						ConstantAccountManagement_N24.Col_TestCaseName);

				if (sTestCaseName.toLowerCase().contains(strTestCase.toLowerCase())) {
					System.out.println("The strTestCaseType is " + strTestCase);

					AccountManagementAction.manageShippingAddresses_N24(iTestCaseRow);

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
	public void tearDownAccountMgmt_CU_AddressSingleDelete_VerifyAtCheckoutTestCase() {
		WebDrFactory.quitDriver();
		
		Reporter.log("The Browsers(s) has been closed successfully");
	
	}

}
