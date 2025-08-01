package com.systemax.selenium.testcases;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.UserRoleVetificationAction;
import com.systemax.selenium.constants.ConstantQuickOrder;
import com.systemax.selenium.constants.ConstantUserRoleVerification_N24;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class CreateRoleResetPasswordOrderPlacePresentAtAdminOrderHistoryTestCase extends BaseClass {
	// public WebDriver driver;

	/** The s test case name. */
	private String sTestCaseName;

	/** The i test case row. */
	public int iTestCaseRow;

	/** The Browser index. */

	/** The File main excel. */
	public String TestData2;
	BrowserLaunch objBrowserLaunch = new BrowserLaunch();

	@Test
	public void CreateRoleResetPasswordOrderPlacePresentAtAdminOrderHistory() throws Throwable {

		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched");
			objBrowserLaunch.Launch();

			String FileName = PropertyLoader.getInstance().getProperty("FileName");
			Log.debug("The File Path and name of the file is" + FileName);
			ExcelUtils.setExcelFile(FileName, "UserRolesVerification_N24");

			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantUserRoleVerification_N24.Col_TestCaseName);
			System.out.println("testcase row is=" + iTestCaseRow);

			while (iTestCaseRow >= 1) {
				String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_TestCaseName);

				if (sTestCaseName.toLowerCase().equalsIgnoreCase(strTestCase.toLowerCase())) {
					System.out.println("The strTestCaseType is " + strTestCase);

					UserRoleVetificationAction.createRoleResetPasswordOrderPlaceAdminOrderHistory(iTestCaseRow,
							strTestCase);
					Reporter.log(sTestCaseName + " passed successfully");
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
	public void tearDownCreateRoleResetPasswordOrderPlacePresentAtAdminOrderHistoryTestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}

}
