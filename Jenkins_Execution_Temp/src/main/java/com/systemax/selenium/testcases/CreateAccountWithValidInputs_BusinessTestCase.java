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

public class CreateAccountWithValidInputs_BusinessTestCase extends BaseClass {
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
	public void CreateAccountWithValidInputs_Business() throws Throwable {
		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched");
			oBrowserLaunch.Launch();

			// String filePath =
			// PropertyLoader.getInstance().getProperty("InputDataFilePath");
			// Log.debug("The File Path and name of the file is" + filePath);
			String FileName = PropertyLoader.getInstance().getProperty("FileName");

			System.out.println("The File Path and name of the file is" + TestData2);

			ExcelUtils.setExcelFile(FileName, "CreateMulAccounts_Old_N24");

			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantCreateAccounts_N24.Col_TestCaseName);

			Log.debug(("iTesrCaseRow1=" + iTestCaseRow));

			String strTestcaseType = "";
			String strTestCase = "";
			String strCustomerType = "";

			while (iTestCaseRow >= 1) {
				System.out.println("iTestCaseRow=>" + iTestCaseRow);
				strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantCreateAccounts_N24.Col_TestCaseName);
				strCustomerType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_CustomerType);
				strTestcaseType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_TestCaseType);

				if (strTestCase.contains("CreateMultipleAccounts_WithValidInputsTestCase")) {

					// System.out.println("The TestCaseName is " +
					// strTestCase);
					System.out.println("strCustomerType + ::==> " + strCustomerType);
					Reporter.log("strCustomerType +  ::==> " + strCustomerType);

					CreateNewUserAccountAction.CreateAccountWithValidInputs_N24(iTestCaseRow, strCustomerType,
							strTestcaseType);

					Reporter.log(sTestCaseName + " pass sucessfully.");
					break;

				}
				Reporter.log(" ");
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
	public void tearDownCreateAccountWithValidInputs_BusinessTestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}

}
