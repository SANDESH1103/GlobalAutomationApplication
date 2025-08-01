package com.systemax.selenium.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.GlobalVariables;
import com.systemax.selenium.action.SignInAction;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantMain_N24;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.Utils;

// TODO: Auto-generated Javadoc
/**
 * The Class BrowserSignIn.
 */
/** This test case is for Browser sign in Functionality **/

// @Listeners(ListenerClass.class)
public class BrowserSignIn {
	WebDriver driver;
	// public BrowserSignIn(WebDriver driver) {
	// super(driver);
	//
	// }

	/** The driver. */
	// public WebDriver driver;

	/** The s test case name. */
	private String sTestCaseName;

	/** The i test case row. */
	public int iTestCaseRow;

	/** The Browser index. */
	public int BrowserIndex;

	/** The File main excel. */
	public String FileMainExcel;

	/**
	 * Sign in.
	 *
	 * @throws Throwable
	 *             the exception
	 */
	@Test
	public void SignIn() throws Throwable {
		// DOMConfigurator.configure("log4j.xml");

		sTestCaseName = Utils.getTestCaseName(this.toString());

		Log.startTestCase(sTestCaseName);

		// PropertiesFileReading.FileReading();

		FileMainExcel = PropertyLoader.getInstance().getProperty("FileName");

		if (GlobalVariables.environmentFromController != null || GlobalVariables.urlEnvironmentFromController != null) {
			if (ConstantMain.ENVIRONMENT.equalsIgnoreCase("UAT")
					|| GlobalVariables.urlEnvironmentFromController.toLowerCase().contains("uat")) {
				FileMainExcel = PropertyLoader.getInstance().getProperty("FileName");
			} else {
				FileMainExcel = PropertyLoader.getInstance().getProperty("FileName_QA");
			}
		}

		// SheetName =PropertyLoader.getInstance().getProperty("SheetName2");

		System.out.println("The File Path and name of the file is=> " + FileMainExcel);

		ExcelUtils.setExcelFile(FileMainExcel, "Main_N24");

		iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantMain_N24.Col_TestCaseName);

		System.out.println("testcase row is=> " + iTestCaseRow);

		BrowserIndex = ExcelUtils.getRowContains(sTestCaseName, ConstantMain_N24.Col_Browser);

		System.out.println("the BrowserIndex is =:" + BrowserIndex);

		Utils.OpenBrowser(iTestCaseRow);

		CommonMethods.handling_OfferActivation_Frame_lowTimeNew();
		CommonMethods.handleFeedBackSurveyPopup_New();

		SignInAction.Signin_N24(iTestCaseRow);
	}

}
