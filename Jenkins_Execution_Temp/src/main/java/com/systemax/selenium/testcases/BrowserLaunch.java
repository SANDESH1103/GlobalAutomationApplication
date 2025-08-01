package com.systemax.selenium.testcases;

import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.Utils;

public class BrowserLaunch {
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

	/** The Sheet name. */
	public String SheetName;

	// Utils utils=new Utils();

	// @Test
	public void Launch() throws Throwable {
		Launch(false);
	}

	public void Launch(boolean viewInIncognito) throws Throwable {

		// DOMConfigurator.configure("log4j.xml");

		sTestCaseName = Utils.getTestCaseName(this.toString());

		Log.startTestCase(sTestCaseName);

		// PropertiesFileReading.FileReading();

		FileMainExcel = PropertyLoader.getInstance().getProperty("FileName");

		// if (GlobalVariables.environmentFromController != null ||
		// GlobalVariables.urlEnvironmentFromController != null) {
		// if (ConstantMain.ENVIRONMENT.equalsIgnoreCase("UAT")
		// ||
		// GlobalVariables.urlEnvironmentFromController.toLowerCase().contains("uat"))
		// {
		// FileMainExcel = PropertyLoader.getInstance().getProperty("FileName");
		// } else {
		// FileMainExcel =
		// PropertyLoader.getInstance().getProperty("FileName_QA");
		// }
		// }

		// if(GlobalVariables.userName!=null) {
		// FileMainExcel = GlobalVariables.MainDataExcelPath;
		// }else {
		// FileMainExcel = PropertyLoader.getInstance().getProperty("FileName");
		// }

		// SheetName =PropertyLoader.getInstance().getProperty("SheetName2");

		System.out.println("The File Path and name of the file is" + FileMainExcel);

		ExcelUtils.setExcelFile(FileMainExcel, "Main");

		iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantMain.Col_TestCaseName);

		System.out.println("testcase row is=" + iTestCaseRow);

		BrowserIndex = ExcelUtils.getRowContains(sTestCaseName, ConstantMain.Col_Browser);

		System.out.println("the BrowserIndex is =:" + BrowserIndex);

		if (viewInIncognito) {
			// driver = Utils.OpenBrowser(viewInIncognito);
			Utils.OpenBrowser(viewInIncognito);
		} else {
			// driver = Utils.OpenBrowser(iTestCaseRow);
			Utils.OpenBrowser(iTestCaseRow);
		}

		// *** sandesh recification for no session found session id null

		// new BaseClass(driver);

		Thread.sleep(1000);

		// CommonMethods.handling_OfferActivation_Frame_lowTime();

		// *** _sandesh 14may2024 recification for reduce execution time

		// CommonMethods.handling_OfferActivation_Frame_lowTimeNew();

	}

	public void LaunchWithURL(String url) throws Throwable {
		Utils.OpenBrowserWithURL(url);
		// new BaseClass(driver);

		Thread.sleep(1000);

		// CommonMethods.ltkPopupCloseButtonExist();
	}
}
