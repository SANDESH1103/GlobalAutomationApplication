package com.systemax.selenium.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.AccountManagementAction;
import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.constants.ConstantChangePassword;
import com.systemax.selenium.constants.ConstantQuickOrder;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class AccountMgmtChangePasswordTestCase2 extends BaseClass{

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
	public void ChangePassword() throws Throwable {
		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched");
			oBrowserLaunch.Launch();
			//AccountManagementAction accountManagementAction=new AccountManagementAction(driver);
			TestData2 = PropertyLoader.getInstance().getProperty("NewPasswordExcel");
			Reporter.log("the File TestData2 is read" + TestData2);

			System.out.println("The File Path and name of the file is" + TestData2);

			ExcelUtils.setExcelFile(TestData2, "ChangePassword");

			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantChangePassword.Col_TestCaseName);

			System.out.println("testcase row is=" + iTestCaseRow);

			while (iTestCaseRow >= 1) {
				String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantChangePassword.Col_TestCaseName);

				if (sTestCaseName.toLowerCase().contains(strTestCase.toLowerCase())) {
					AccountManagementAction.ChangePassword(iTestCaseRow);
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
		// start from here

	}

	@AfterClass
	public void tearDownAccountMgmtChangePasswordTestCase2() {
		WebDrFactory.quitDriver();
		
	
		Reporter.log("The Browsers(s) has been closed successfully");
	}

}
