package com.systemax.selenium.testcases;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.UserRoleVetificationAction;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class UserRoleSearchByAssignRoleTestCase extends BaseClass {

	/** The s test case name. */
	private String sTestCaseName;

	/** The Browser index. */

	/** The File main excel. */
	public String TestData2;
	BrowserLaunch objBrowserLaunch = new BrowserLaunch();

	@Test
	public void UserRoleSearchByAssignRole() throws Throwable {

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched");
			objBrowserLaunch.Launch();

			UserRoleVetificationAction.verifySearchByAssignRole_N24(sTestCaseName, subTCList, objSA);

			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

			Reporter.log("The " + sTestCaseName + " passed successfully");
		} catch (Throwable e) {
			// If in case you got any exception during the test, it will mark
			// your test as Fail in the test result sheet
			// ExcelUtils.setCellData("Fail", iTestCaseRow,
			// ConstantQuickOrder.Col_Result);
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
	public void tearDownUserRoleSearchByAssignRoleTestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}

}
