package com.systemax.selenium.page;

import java.text.ParseException;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class QuickOrderPage extends BaseClass {
	
	 Actions action = new Actions(getInstance().getDriver());
	//static WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	public static WebElement   element;

	/** The methodeName. */
	private static String methodeName = "";

	public static void click_QuickOrderLink() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuickOrderPage.QuickOrderLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuickOrderPage.QuickOrderLink")), methodeName);
	}

	public static void click_QuickOrderAddToCartButton() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuickOrderPage.AddToCartButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuickOrderPage.AddToCartButton")), methodeName);
	}

	public static void click_QuickOrderAddMoreItemLink() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuickOrderPage.QuickOrderAddMoreItemLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuickOrderPage.QuickOrderAddMoreItemLink")),
				methodeName);
	}

	public static WebElement   get_QuickOrderUploadFileLink() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuickOrderPage.QuickOrderUploadFileLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuickOrderPage.QuickOrderUploadFileLink")),
				methodeName);
	}

	public static void click_UploadDocumentLink() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuickOrderPage.UploaddocumentLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuickOrderPage.UploaddocumentLink")), methodeName);
	}

	public static void click_UploadFileLink() throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("QuickOrderPage.UploadFileLink"), 10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuickOrderPage.UploadFileLink")));
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("QuickOrderPage.UploadFileLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),

				By.xpath(PropertyLoader.getInstance().getProperty("QuickOrderPage.UploadFileLink")), methodeName);

	}

	public static void enter_UploadFilePath(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(), By.xpath("//*[@class='uploadInput']"), element, methodeName);
	}
}
