package com.systemax.selenium.page;

import java.text.ParseException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class NewProductsPage  extends BaseClass{
	/** The methodeName. */
	private static String methodeName = "";
	
	public static void click_VideoBannerPlay() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewProdutsPage.VideoBannerPlayButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewProdutsPage.VideoBannerPlayButton")),
				methodeName);
	}

	public static void click_VidewTempleteCrossIcon() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewProdutsPage.VideoBannerCloseButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewProdutsPage.VideoBannerCloseButton")),
				methodeName);
	}

	public static WebElement get_RecommandedCaresouleProductName() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("NewProdutsPage.RecommandedProduct.CaresouleProductName"),
				1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("NewProdutsPage.RecommandedProduct.CaresouleProductName")));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("NewProdutsPage.RecommandedProduct.CaresouleProductName")),
				methodeName);
	}

	public static WebElement get_RecommandedCaresouleProductKey() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("NewProdutsPage.RecommandedProduct.CaresouleProductKey"), 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("NewProdutsPage.RecommandedProduct.CaresouleProductKey")));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("NewProdutsPage.RecommandedProduct.CaresouleProductKey")),
				methodeName);
	}

	public static void click_RecommandedProductAddToCart() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("NewProdutsPage.RecommandedProduct.CaresouleProductAddToCartButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("NewProdutsPage.RecommandedProduct.CaresouleProductAddToCartButton")),
				methodeName);
	}

}
