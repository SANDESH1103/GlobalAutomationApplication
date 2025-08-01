package com.systemax.selenium.page;

import java.text.ParseException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class RecommandedWidgetsPage extends BaseClass {


	Actions action = new Actions(getInstance().getDriver());
	//static WebDriverWait wait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(30));
	public static WebElement   element;

	/** The methodeName. */
	private static String methodeName = "";

	public static void click_RecommandedWidgetBuildingSuppliesTile() {
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultpage.BuildingMaterialText")));
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("SearchResutlpage.BuildingMaterialText")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultpage.BuildingMaterialText")),
				methodeName);
	}

	public static void click_RecommandedWidgetFirstProduct() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResutlpage.FirstProduct")), methodeName);
	}

	public static void click_RecommandedWidgetFirstSearchedAddToCartButton() throws InterruptedException {
		Thread.sleep(2000);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultpage.AddToCartButton")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultpage.AddToCartButton")), methodeName);

	}

	public static void click_CartsAndTrucks() throws Exception {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("InventoryClearancePage.CartAndTrucksFilterLink"),
				50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.CartAndTrucksFilterLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.CartAndTrucksFilterLink")),
				methodeName);

	}

	public static void click_JanitorialAndFacilityMaintenance() throws Exception {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("InventoryClearancePage.JanitorialAndFacilityMaintenanceFilterLink"), 50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("InventoryClearancePage.JanitorialAndFacilityMaintenanceFilterLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("InventoryClearancePage.JanitorialAndFacilityMaintenanceFilterLink")),
				methodeName);

	}

	public static void click_ClearAll() throws Exception {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("InventoryClearancePage.AppliedFilters.ClearAllLink"), 50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.AppliedFilters.ClearAllLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("InventoryClearancePage.AppliedFilters.ClearAllLink")),
				methodeName);

	}

	public static void click_ViewAllLink() throws Exception {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browse.ViewAllLink"), 15);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browse.ViewAllLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browse.ViewAllLink")),
				methodeName);

	}

	public static void click_ViewLessLink() throws Exception {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browse.ViewLessLink")), 15);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browse.ViewLessLink"), 2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browse.ViewLessLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browse.ViewLessLink")),
				methodeName);

	}

	public static void click_UpArrowSign() throws Exception {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browse.Arrowsign"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browse.Arrowsign")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browse.Arrowsign")),
				methodeName);

	}

	public static void click_downArrowSign() throws Exception {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browse.Arrowsign"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browse.Arrowsign")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browse.Arrowsign")),
				methodeName);

	}

	public static void click_CacelIconOnPillButton() throws Exception {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("InventoryClearancePage.AppliedFilters.CancelIcon"),
				50);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.AppliedFilters.CancelIcon")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.AppliedFilters.CancelIcon")),
				methodeName);

	}

	public static WebElement   get_PrimeCategoryFilterCount(int i) throws ParseException {
		String xpath = PropertyLoader.getInstance()
				.getProperty("InventoryClearancePage.Browse.PrimeCategoryLeftNavigationList") + "[" + i + "]";
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + xpath, 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(xpath + PropertyLoader.getInstance()
								.getProperty("InventoryClearancePage.Browse.PrimeCategoryFilterProductCount")),
						methodeName);
	}

	public static void click_LeftNavigationCategoryLink(String categoryName, int i) throws Exception {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ClearancePage.Browse.PrimeCategoryLinkList") + "["
						+ i + "]" + PropertyLoader.getInstance().getProperty("ClearancePage.Browse.PrimeCategoryLink"),
				2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ClearancePage.Browse.PrimeCategoryLinkList") + "["
						+ i + "]"
						+ PropertyLoader.getInstance().getProperty("ClearancePage.Browse.PrimeCategoryLink")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ClearancePage.Browse.PrimeCategoryLinkList") + "["
						+ i + "]" + PropertyLoader.getInstance().getProperty("ClearancePage.Browse.PrimeCategoryLink")),
				categoryName);

	}

}
