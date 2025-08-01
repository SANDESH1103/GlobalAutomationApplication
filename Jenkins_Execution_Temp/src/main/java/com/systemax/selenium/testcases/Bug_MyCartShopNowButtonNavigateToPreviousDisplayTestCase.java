package com.systemax.selenium.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.ViewCartAction;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class Bug_MyCartShopNowButtonNavigateToPreviousDisplayTestCase extends BaseClass{



	/** The test case name. */
	public String sTestCaseName;

	/** The objBrowserLaunch. */
	BrowserLaunch objBrowserLaunch = new BrowserLaunch();

	@Test
	public void MyCartShopNowButtonNavigateToPreviousPageCatNavigationL1CatDisplay() throws Throwable {

		try {
			sTestCaseName = Utils.getTestCaseName(this.toString());

			Reporter.log("Step 1: The Browser launched 1");
			objBrowserLaunch.Launch();
			//ViewCartAction viewCartAction=new ViewCartAction(driver);
			ViewCartAction.verifyViewCartMegaMenuPrimeCatL1CatDisplay();

			Reporter.log("The " + sTestCaseName + " passed successfully");

		} catch (Throwable e) {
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
	public void tearDownBug_MyCartShopNowButtonNavigateToPreviousPageCatNavigationL1CatDisplayTestCase() {
		WebDrFactory.quitDriver();
		
			Reporter.log("The Browsers(s) has been closed successfully");
		
	}
}
