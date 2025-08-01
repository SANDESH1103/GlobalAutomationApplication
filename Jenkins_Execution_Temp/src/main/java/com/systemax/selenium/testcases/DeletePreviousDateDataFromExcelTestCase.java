package com.systemax.selenium.testcases;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class DeletePreviousDateDataFromExcelTestCase extends BaseClass {

	BrowserLaunch objBrowserLaunch = new BrowserLaunch();

	@Test
	public void DeletePreviousDateDataFromExcel() throws Throwable {
		try {
			objBrowserLaunch.Launch();
			ExcelUtils.deletePreviousDateDataFromExcel();
		} catch (Throwable e) {

			throw (e);
		}

	}

	@AfterClass
	public void tearDownDeletePreviousDateDataFromExcelTestCase() {
		WebDrFactory.quitDriver();

		Reporter.log("The Browsers(s) has been closed successfully");

	}
}
