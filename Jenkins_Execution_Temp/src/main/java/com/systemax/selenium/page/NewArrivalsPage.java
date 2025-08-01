package com.systemax.selenium.page;

import java.text.ParseException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class NewArrivalsPage  extends BaseClass{
	/** The methodeName. */
	private static String methodeName = "";
	public static void click_NewArrivals() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.NewArrivalsLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.NewArrivalsLink")), methodeName);
	}

	public static void click_SafetyAndSecurity() throws Exception {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.SafetyAndSecutityFilterLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.SafetyAndSecutityFilterLink")),
				methodeName);

	}

	public static void click_FoodServiceAndRetail() throws Exception {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.FoodserviceAndRetailFilterLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.FoodserviceAndRetailFilterLink")),
				methodeName);

	}

	public static void click_JanitorialAndFacilityMaintenance() throws Exception {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("NewArrivlasPage.JanitorialAndFacilityMaintenanceFilterLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("NewArrivlasPage.JanitorialAndFacilityMaintenanceFilterLink")),
						methodeName);

	}

	public static void click_ViewAllLink() throws Exception {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.Browse.ViewAllLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.Browse.ViewAllLink")), methodeName);

	}

	public static WebElement get_PrimeCategoryFilterCount(int i) throws ParseException {

		String xpath = PropertyLoader.getInstance().getProperty("NewArrivlasPage.Browse.PrimeCategoryLinkList") + "["
				+ i + "]";
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + xpath, 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(xpath), methodeName);
	}

	public static void click_LeftNavigationCategoryLink(String categoryName, int i) throws Exception {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("NewArrivlasPage.Browse.PrimeCategoryLinkList")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("NewArrivlasPage.Browse.PrimeCategoryLink"),
				2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.Browse.PrimeCategoryLinkList") + "["
						+ i + "]"
						+ PropertyLoader.getInstance().getProperty("NewArrivlasPage.Browse.PrimeCategoryLink")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.Browse.PrimeCategoryLinkList") + "["
						+ i + "]"
						+ PropertyLoader.getInstance().getProperty("NewArrivlasPage.Browse.PrimeCategoryLink")),
				categoryName);

	}

	public static  WebElement get_TrendingNowTileProductName(String strXpath) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath + PropertyLoader.getInstance()
				.getProperty("NewArrivlasPage.TrendingNowCarasole.ProductTile.ProductName"), 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + PropertyLoader
				.getInstance().getProperty("NewArrivlasPage.TrendingNowCarasole.ProductTile.ProductName")));

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(strXpath + PropertyLoader.getInstance()
								.getProperty("NewArrivlasPage.TrendingNowCarasole.ProductTile.ProductName")),
						methodeName);
	}

	public static WebElement get_TrendingNowTileProductKey(String strXpath) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath + PropertyLoader.getInstance()
				.getProperty("NewArrivlasPage.TrendingNowCarasole.ProductTile.ProductKey"), 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + PropertyLoader
				.getInstance().getProperty("NewArrivlasPage.TrendingNowCarasole.ProductTile.ProductKey")));

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(strXpath + PropertyLoader.getInstance()
								.getProperty("NewArrivlasPage.TrendingNowCarasole.ProductTile.ProductKey")),
						methodeName);
	}

	public static void click_TrendingNowTileAddToCart(String strXpath) throws Exception {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strXpath
						+ PropertyLoader.getInstance()
								.getProperty("NewArrivlasPage.TrendingNowCarasole.ProductTile.ProductAddToCartButton"),
				2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + PropertyLoader
				.getInstance().getProperty("NewArrivlasPage.TrendingNowCarasole.ProductTile.ProductAddToCartButton")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance()
						.getProperty("NewArrivlasPage.TrendingNowCarasole.ProductTile.ProductAddToCartButton")),
				methodeName);

	}

}
