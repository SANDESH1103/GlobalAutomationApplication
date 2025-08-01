package com.systemax.selenium.testcases;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.CreateNewUserAccountAction;
import com.systemax.selenium.constants.ConstantCreateAccounts_N24;
import com.systemax.selenium.constants.ConstantQuickOrder;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class CreateMultipleAccounts_WithValidInputsTestCase extends BaseClass {

	// public WebDriver driver;

	/** The s test case name. */
	private String sTestCaseName;

	/** The i test case row. */
	public int iTestCaseRow;

	/** The Browser index. */

	/** The File main excel. */
	public String TestData2;
	BrowserLaunch oBrowserLaunch = new BrowserLaunch();

	@Test
	public void CreateMultipleAccounts_WithValidInputs() throws Throwable {
		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched");
			oBrowserLaunch.Launch();
			
			// CreateAccounts <= present>
			//
			// CreateMulAccounts_Old
			// Multiple_Login
			// Multiple_UsersLogin

			String filePath = PropertyLoader.getInstance().getProperty("InputDataFilePath");
			Log.debug("The File Path and name of the file is" + filePath);

			String FileName = PropertyLoader.getInstance().getProperty("FileName");

			System.out.println("The File Path and name of the file is" + TestData2);

			System.out.println("The File Path and name of the file is" + TestData2);

			ExcelUtils.setExcelFile(FileName, "CreateAccounts_N24");
			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantCreateAccounts_N24.Col_TestCaseName);
			System.out.println("iTestCaseRow=> " + iTestCaseRow);

			String strTestcaseType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantCreateAccounts_N24.Col_TestCaseType);
			String strCustomerType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantCreateAccounts_N24.Col_CustomerType);

			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantCreateAccounts_N24.Col_TestCaseName);
			Log.debug(("iTesrCaseRow1=" + iTestCaseRow));

			CreateNewUserAccountAction.CreateAccountWithValidInputs_N24(iTestCaseRow, strCustomerType, strTestcaseType);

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
	public void tearDownCreateMultipleAccounts_WithValidInputsTestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}

}
