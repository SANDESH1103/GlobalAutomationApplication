package com.systemax.selenium.testcases;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.DBConnectAction;
import com.systemax.selenium.constants.ConstantDataBaseAccess;
import com.systemax.selenium.constants.ConstantQuickOrder;
//import com.systemax.selenium.page.BaseClass;
//import com.systemax.selenium.utility.ConstantQuickOrder;
//import com.systemax.selenium.utility.ConstantVerifyAddToCartFunctionality;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class DataResetInSQLDatabaseTestCase extends BaseClass {
	// public WebDriver driver;

	/** The s test case name. */
	private String sTestCaseName;

	/** The i test case row. */
	public int iTestCaseRow;

	/** The Browser index. */

	/** The File main excel. */
	public String TestData2;

	/** The objBrowserLaunch. */
	BrowserLaunch objBrowserLaunch = new BrowserLaunch();

	@Test
	public void DataResetInSQLDatabase() throws Throwable {

		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());
			// Reporter.log("Step 1: The Browser launched");
			// objBrowserLaunch.Launch();

			TestData2 = PropertyLoader.getInstance().getProperty("FileName");
			Reporter.log("the File TestData2 is read" + TestData2);

			System.out.println("The File Path and name of the file is" + TestData2);

			ExcelUtils.setExcelFile(TestData2, "DataResetInDatabase");

			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantDataBaseAccess.Col_TestCaseName);
			System.out.println("testcase row is=" + iTestCaseRow);

			while (iTestCaseRow >= 1) {
				// ====================================
				String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantDataBaseAccess.Col_TestCaseName);
				// String strSelectSingleColumn =
				// ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantDataBaseAccess.Col_SelectSingleColumn);

				String strDB_Query = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantDataBaseAccess.Col_DB_Query);
				String strDB_PARAMETER1 = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantDataBaseAccess.Col_DB_PARAMETER1);
				// String strDB_PARAMETER2 =
				// ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantDataBaseAccess.Col_DB_PARAMETER2);

				String strColumnName = "ITEM_KEY";
				// String strOrderNo = "12638706";
				// String QUERY1 = "select * from PCS_ORDER_TRACKING where
				// division_key=1 and order_key='" + strOrderNo
				// + "'";
				// QUERY1 = "Update Pcs_Contact Set Count_Logon_Try=1
				// Where(Email) Like '%TestAutoUSBUForgotPassword@yahoo.com%'";

				String strCustomQry = strDB_Query + strDB_PARAMETER1;

				// String strOutput =
				// DBConnectAction.updateSQLQuery(strCustomQry, "",
				// strColumnName, "DML");
				// System.out.println("strOutput=> " + strOutput);
				// System.out.println("DB tested");
				// ====================================

				if (sTestCaseName.toLowerCase().contains(strTestCase.toLowerCase())) {
					System.out.println("The strTestCaseType is " + strTestCase);

					String strOutput = DBConnectAction.updateSQLQuery(strCustomQry, "", strColumnName, "DML");
					System.out.println("strOutput=> " + strOutput);
					System.out.println("DB tested");

					Reporter.log("The " + sTestCaseName + " passed successfully");
					// break;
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
	public void tearDownDataResetInSQLDatabaseTestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");
	}

}
