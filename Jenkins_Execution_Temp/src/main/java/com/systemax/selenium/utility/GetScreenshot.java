package com.systemax.selenium.utility;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.constants.ConstantMain;

public class GetScreenshot extends BaseClass {

	
	
//	public GetScreenshot(WebDriver driver) {
//		super(driver);
//		
//	}

	//private static  GetScreenshot getScreenshot=new GetScreenshot(getInstance().getDriver()); 

//	String  strSessionID=(String) SessionUtils.getSessionAttribute("sessionid");
//	WebDriver driver = WebDrFactory.driverMap.get(SessionUtils.getID());

//		public WebDriver getDriver() {
//				return driver;
//		}
//		
//		public static GetScreenshot getInstance() {
//			return getScreenshot;
//	}

	// public static String capture(String screenshotName) throws IOException {
	// TakesScreenshot ts = (TakesScreenshot) driver;
	// File source = ts.getScreenshotAs(OutputType.FILE);
	// String dest = System.getProperty(&amp;quot;user.dir&amp;quot;) +
	// &amp;quot;/ErrorScreenshot/&amp;quot; + screenshotName +
	// &amp;quot;.png&amp;quot;;
	// File destination = new File(dest);
	// FileUtils.copyFile(source, destination);
	//
	// return dest;
	// }

	/**
	 * Take screenshot.
	 *
	 * @param driver
	 *            the driver
	 * @param sTestCaseName
	 *            the s test case name
	 * @throws Throwable
	 *             the exception
	 */
	public static  void takeScreenshotWithName(String sTestCaseName) throws Throwable {
		try {
			File scrFile = ((TakesScreenshot) getInstance().getDriver()).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(scrFile, new File(ConstantMain.Root_Path_ScreenShot
					+ ConstantMain.TimeStamp_MMDDYYYY + sTestCaseName + ".jpg"));

		} catch (Throwable e) {
			Log.error("Class Utils | Method takeScreenshot | Exception occured while capturing ScreenShot : "
					+ e.getMessage());
			throw new Exception();
		}
	}
}