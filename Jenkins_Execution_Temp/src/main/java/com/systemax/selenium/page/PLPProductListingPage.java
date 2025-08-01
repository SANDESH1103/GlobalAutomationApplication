package com.systemax.selenium.page;

import java.text.ParseException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class PLPProductListingPage extends BaseClass{


	 Actions action = new Actions(getInstance().getDriver());
	//static WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	public static WebElement  element;

	/** The methodeName. */
	private static String methodeName = "";

	public static WebElement  rightArrow() {
		WebElement element = null;
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("PlpVerifyLeftToRightNavigation.RightNavigationArrow")))) {
			element = getInstance().getDriver().findElement(By.xpath(
					PropertyLoader.getInstance().getProperty("PlpVerifyLeftToRightNavigation.RightNavigationArrow")));
		} else {
			Reporter.log("Invalid Arrow");
		}
		return element;
	}

	public static WebElement  leftArrow() {
		WebElement element = null;
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("PlpVerifyLeftToRightNavigation.LeftNavigationArrow")))) {
			element = getInstance().getDriver().findElement(By.xpath(
					PropertyLoader.getInstance().getProperty("PlpVerifyLeftToRightNavigation.LeftNavigationArrow")));
		} else {
			Reporter.log("Invalid Arrow");
		}
		return element;
	}

	public static void click_CompareButton() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.CompareButton"), 10);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.CompareButton")), methodeName);
	}

	public static void click_CompareBackButton() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.CompareBackButton"), 3);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.CompareBackButton")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.CompareBackButton")), methodeName);
	}

	public static void click_CompareClearLink() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.CompareClearLink"), 15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.CompareClearLink")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.CompareClearLink")), methodeName);
	}

	public static WebElement get_CompareErrorMessage() throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.CompareError"), 10);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.CompareError")), methodeName);
	}

	public static WebElement  get_SpecificFilter(String strXpath, int k) {

		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.CategoryLink")
		// + "[" + k + "]"));
		//
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + "[" + k + "]"));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath + "[" + k + "]"), methodeName);
	}

	public static WebElement  get_ResultCount() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.SearchResult"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.SearchResult")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.SearchResult")), methodeName);
	}

	public static void click_ShowMoreButton() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.PaginationShowMoreButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.PaginationShowMoreButton")),
				methodeName);
	}

	public static WebElement  get_PaginationItemsTotalCount() throws ParseException, InterruptedException {
		Thread.sleep(1000);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.PaginationItemsTotalCountText"), 25);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.PaginationItemsTotalCountText")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.PaginationItemsTotalCountText")),
				methodeName);
	}

	public static void click_SortByListBox() throws Throwable {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.SortByListBox")));
		if (ConstantMain.Is_CA_Locale) {
			// ***Canada popup
			CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
		}
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.SortByListBox")), methodeName);
	}

	public static WebElement  get_SortByListBoxElements(int i) {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.SortByListBoxElemetnsPre") + "[" + i
						+ "]" + PropertyLoader.getInstance().getProperty("Products.PLP.SortByListBoxElemetnsPost")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.SortByListBoxElemetnsPre") + "[" + i
						+ "]" + PropertyLoader.getInstance().getProperty("Products.PLP.SortByListBoxElemetnsPost")),
				methodeName);
	}

	public static void click_SortByListBoxElements(int i) {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.SortByListBoxElemetnsPre") + "[" + i
						+ "]" + PropertyLoader.getInstance().getProperty("Products.PLP.SortByListBoxElemetnsPost")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.SortByListBoxElemetnsPre") + "[" + i
						+ "]" + PropertyLoader.getInstance().getProperty("Products.PLP.SortByListBoxElemetnsPost")),
				methodeName);
	}

	public static WebElement  get_SearchedItemPrice(int i) {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("Products.PLP.SearchedItemPrice")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(
				getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")
						+ "[" + i + "]" + PropertyLoader.getInstance().getProperty("Products.PLP.SearchedItemPrice")),
				methodeName);
	}

	public static WebElement  get_SearchedOutOfStockItemPrice(int i) {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("Products.PLP.SearchedOutOfStockItemPrice")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("Products.PLP.SearchedOutOfStockItemPrice")),
				methodeName);
	}

	public static WebElement  get_SearchedItemName(int i) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "["
								+ i + "]" + PropertyLoader.getInstance().getProperty("Products.PLP.SearchedItemName"),
						10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("Products.PLP.SearchedItemName")));

		return CommonMethods.getElement(
				getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")
						+ "[" + i + "]" + PropertyLoader.getInstance().getProperty("Products.PLP.SearchedItemName")),
				methodeName);
	}

	public static WebElement  get_SearchedPkgedItemSingleQty(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("Products.PLP.SearchedPkgedItemSingleQty")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("Products.PLP.SearchedPkgedItemSingleQty")),
				methodeName);
	}

	public static void click_PaginationNextButton() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.PaginationNextButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.PaginationNextButton")), methodeName);
	}

	public static WebElement  get_ProductItemKey(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("Products.PLP.ProductItemKey");

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static WebElement  get_ProductQty(int i) throws ParseException {

		String strXpath = PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("Products.PLP.ItemQtylistbox");

		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 1);
		if (!isElementPresent) {
			strXpath = PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
					+ PropertyLoader.getInstance().getProperty("Products.PLP.ItemQtyTextBox");
		}
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_AddToCartButton(int i) {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("Products.PLP.ItemAddToCartButton")));

		CommonMethods.clickElement(
				getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")
						+ "[" + i + "]" + PropertyLoader.getInstance().getProperty("Products.PLP.ItemAddToCartButton")),
				methodeName);
	}


	public static void click_FindButton() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HvacAndFans.FilterFinderSection.FindButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HvacAndFans.FilterFinderSection.FindButton")),
				methodeName);
	}

	public static void click_GridView() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")), methodeName);
	}

	public static void click_ListView() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTab")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTab")), methodeName);
	}

	public static WebElement  get_AttributeValue(int i, int j) throws ParseException {

		String attributeXpath = PropertyLoader.getInstance()
				.getProperty("Plp.LeftFilters.FilterAttributeGrid.AttributeName");
		String xpath = PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FiltersList") + "[" + (i + 1) + "]"
				+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterNameGrid")
				+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterAttributeGrid")
				+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterAttributeGrid.AttributeNameList")
				+ "[" + j + "]";

		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + xpath
				+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterAttributeGrid.PriceAttributeName"),
				1);
		if (isElementPresent) {
			attributeXpath = PropertyLoader.getInstance()
					.getProperty("Plp.LeftFilters.FilterAttributeGrid.PriceAttributeName");
		}

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath + attributeXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(xpath + attributeXpath), methodeName);
	}

	public static void click_LeftNavigationFilterGridArrow(int i) throws ParseException {

		String xpath = PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FiltersList") + "[" + (i + 1) + "]"
				+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterNameGrid")
				+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.Arrow");

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + xpath, 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(xpath), methodeName);
	}

	public static void click_LeftNavigationFilterViewAll(int i) throws ParseException {

		String xpath = PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FiltersList") + "[" + (i + 1) + "]"
				+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterNameGrid")
				+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterAttributeGrid")
				+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterAttributeGrid.ViewAllLink");

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + xpath, 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(xpath), methodeName);
	}

	public static void checkBox_attributeValue(String attributeValue, int i, int j) {
		try {

			String xapth = PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FiltersList") + "[" + (i + 1) + "]"
					+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterNameGrid")
					+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterAttributeGrid")
					+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterAttributeGrid.AttributeNameList")
					+ "[" + j + "]"
					+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterAttributeGrid.AttributeCheckbox");

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xapth));

			CommonMethods.selectCheckBoxElement(getInstance().getDriver(), By.xpath(xapth), attributeValue);

		} catch (Exception e) {
			System.out.println("Attrbute value checkbox not present");
		}
	}

	public static WebElement  get_ShippingDaysInfo(int i) {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("Products.PLP.ProductShippingDaysInfo")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("Products.PLP.ProductShippingDaysInfo")),
				methodeName);

	}

	public static WebElement  get_HeroSectionAttributeName(int i) {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
						+ PropertyLoader.getInstance()
								.getProperty("Products.PLP.ProductHeroAttributeSection.AttributeName")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
								+ PropertyLoader.getInstance()
										.getProperty("Products.PLP.ProductHeroAttributeSection.AttributeName")),
				methodeName);
	}

	public static WebElement  get_HeroSectionAttributeValue(int i) {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
						+ PropertyLoader.getInstance()
								.getProperty("Products.PLP.ProductHeroAttributeSection.AttributeValue")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
								+ PropertyLoader.getInstance()
										.getProperty("Products.PLP.ProductHeroAttributeSection.AttributeValue")),
				methodeName);
	}

	public static WebElement  get_ListViewTabelTitle(int i) {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList") + "[" + i + "]"));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList") + "[" + i + "]"),
				methodeName);
	}

	public static WebElement  get_ListViewTabelHeaderCell(String strXpath, int i) {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelHeaderRowCellList")
						+ "[" + i + "]"));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelHeaderRowCellList") + "[" + i + "]"),
				methodeName);
	}

	public static void click_ListViewTabelShowAll(String strXpath) {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabel.ShowallButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabel.ShowallButton")),
				methodeName);
	}

	public static void click_ListViewAddToCart(String strXpath) {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + PropertyLoader
				.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.Addtocartbutton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(strXpath + PropertyLoader.getInstance()
								.getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.Addtocartbutton")),
						methodeName);
	}

	public static void click_ListViewTableShowAll(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelShowAllButton")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelShowAllButton")),
				methodeName);
	}

	public static void click_ListViewExpandedViewAddToCart(String strXpath) {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + PropertyLoader
				.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.Addtocartbutton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(strXpath + PropertyLoader.getInstance()
								.getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.Addtocartbutton")),
						methodeName);
	}

	public static void click_ListViewExpandedViewHeartIcon(String strXpath) {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + PropertyLoader
				.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.AddtoListHeartIcon")));

		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(strXpath + PropertyLoader.getInstance()
								.getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.AddtoListHeartIcon")),
						methodeName);
	}

	public static void click_AddToListCreateList() throws ParseException {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.AddToList_CreateListLink")), 10);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.AddToList_CreateListLink"), 5);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.AddToList_CreateListLink")),
				methodeName);
	}

	public static void enter_ListName(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.AddToList_NewList_TextBox")), element,
				methodeName);
	}

	public static void click_ListSaveBtn() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.AddToList_SaveButton")), methodeName);

	}

	public static WebElement  get_ItemAddedToListMsg() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.AddToList.ItemAddedToListMsg"), 10);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.AddToList.ItemAddedToListMsg")),
				methodeName);
	}

	public static void click_SiginSucessfullGridCloseIcon() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.AddToList.SignInSucessMsgGridCloseIcon"), 2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Plp.ListView.AddToList.SignInSucessMsgGridCloseIcon")));
		CommonMethods.clickElement(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.AddToList.SignInSucessMsgGridCloseIcon")),
				methodeName);

	}

	public static void click_ListViewGroupTableRow(String strXpath) throws InterruptedException, ParseException {
		Thread.sleep(3000);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 15);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_AddOnListViewCell(String strXpath) throws InterruptedException, ParseException {
		Thread.sleep(3000);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSectionRow.FirstCell"), 20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(strXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSectionRow.FirstCell")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSectionRow.FirstCell")),
				methodeName);
	}

	public static WebElement  get_AddOnListViewItemName(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSection.ProductDetails.ProductName")));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSection.ProductDetails.ProductName")),
				methodeName);
	}

	public static void click_AddOnListViewItemImage(String strXpath) throws InterruptedException {
		Thread.sleep(1000);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSection.ProductDetails.ProductImage")));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSection.ProductDetails.ProductImage")),
				methodeName);
	}

	public static WebElement  get_AddOnListViewItemKey(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSection.ProductDetails.ProductKey")));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSection.ProductDetails.ProductKey")),
				methodeName);
	}

	public static WebElement  get_AddOnListViewItemQty(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSection.ProductDetails.ProductQty")));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSection.ProductDetails.ProductQty")),
				methodeName);
	}

	public static void click_AddOnListViewAddToCart() throws InterruptedException {
		Thread.sleep(1000);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSection.ProductDetails.AddToCart")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSection.ProductDetails.AddToCart")),
				methodeName);
	}

	public static WebElement  get_ListViewExpandedViewItemName(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.ItemName")));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.ItemName")),
				methodeName);
	}

	public static WebElement  get_ListViewExpandedViewItemKey(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.ItemKey")));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.ItemKey")),
				methodeName);
	}

	public static WebElement  get_ListViewPriceBreakSectionPrice(int i) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance()
				.getProperty("Plp.ListView.ExpandedView..PriceBreakSection.PriceBreakRows")
				+ "[" + i + "]"
				+ PropertyLoader.getInstance()
						.getProperty("Plp.ListView.ExpandedView..PriceBreakSection.PriceBreakColumns")
				+ PropertyLoader.getInstance()
						.getProperty("Plp.ListView.ExpandedView..PriceBreakSection.PriceBreakPrice");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static WebElement  get_ListViewItemKey(String strXpath, int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath("(" + strXpath + ")[" + i + "]"));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath("(" + strXpath + ")[" + i + "]"), methodeName);
	}

	public static WebElement  get_ListViewItemKey(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		strXpath = strXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.Table.TableRow.ItemKey");
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static WebElement  get_ListViewItemPrice(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		strXpath = strXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.Table.TableRow.ItemPrice");
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static WebElement  get_ListViewExpandedViewItemQty(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.ItemQty")));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.ItemQty")),
				methodeName);
	}

	public static WebElement  get_ListViewExpandedAttributeDropdownName(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.ExpandedView.AtttributeDropdownList")
						+ "[" + i + "]"));

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Plp.ListView.ExpandedView.AtttributeDropdownList") + "[" + i + "]"),
						methodeName);
	}

	public static WebElement  get_ListViewExpandedAttributeDropdown(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.ExpandedView.AtttributeDropdownList")
				+ "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.ExpandedView.AtttributeDropdownListBox");
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static WebElement  get_ListViewExpandedViewColorVariantName(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("")), methodeName);
	}

	public static WebElement  get_ListViewExpandedViewSelectedColorVariantName(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("")), methodeName);
	}

	public static WebElement  get_ListViewExpandedViewItemPrice(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.ItemPrice")));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.ItemPrice")),
				methodeName);
	}

	public static void click_listViewTopNavigationFtrDropdownListDone() throws InterruptedException {
		Thread.sleep(1000);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Plp.ListView.TopNavigationFilter.Attributedropdown.DoneButton")));

		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Plp.ListView.TopNavigationFilter.Attributedropdown.DoneButton")),
						methodeName);
	}

	public static void click_listViewTopNavigationFilterButton() throws InterruptedException {
		Thread.sleep(1000);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.TopNavigationFilter.FilterButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.TopNavigationFilter.FilterButton")),
				methodeName);
	}

	public static WebElement  get_FilterSectionAttributeName(int i) {

		String strXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.FilterSection.FilterAttributeGridList")
				+ "[" + i + "]";
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + PropertyLoader
				.getInstance().getProperty("Plp.ListView.FilterSection.FilterAttributeGrid.AttributeName")));

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(strXpath + PropertyLoader.getInstance()
								.getProperty("Plp.ListView.FilterSection.FilterAttributeGrid.AttributeName")),
						methodeName);
	}

	public static WebElement  get_FilterSectionAttributeValue(String strAtttributeValueGrid, int i) {

		String strXpath = strAtttributeValueGrid + "[" + i + "]";
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + PropertyLoader
				.getInstance().getProperty("Plp.ListView.FilterSection.FilterAttribute.AttributeValue")));

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(strXpath + PropertyLoader.getInstance()
								.getProperty("Plp.ListView.FilterSection.FilterAttribute.AttributeValue")),
						methodeName);
	}

	public static void click_FilterSectionViewResults() throws InterruptedException {
		Thread.sleep(1000);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.FilterSection.ViewResultButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.FilterSection.ViewResultButton")),
				methodeName);
	}

	public static void click_AppliedFiltersClearAll() throws InterruptedException {
		Thread.sleep(1000);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.AppliedFilterSection.ClearAllLink")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.AppliedFilterSection.ClearAllLink")),
				methodeName);
	}

	public static WebElement  get_PrimeCategoryFilterCount(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String xpath = PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryLinkList") + "[" + i + "]";

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + xpath, 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(xpath), methodeName);
	}

	public static void click_LeftNavigationCategoryLink(String categoryName, int i) throws Exception {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryLinkList") + "["
								+ i + "]" + PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryLink"),
						2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryLinkList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryLink")));

		CommonMethods.clickElementWithJavaScript(
				getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryLinkList")
						+ "[" + i + "]" + PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryLink")),
				categoryName);

	}
	public static void click_SearchedItemName(int i) {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("Products.PLP.SearchedItemName")));

		CommonMethods.clickElement(
				getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")
						+ "[" + i + "]" + PropertyLoader.getInstance().getProperty("Products.PLP.SearchedItemName")),
				methodeName);

	}
	public static WebElement  get_TableRowConstructionTypeDropdown(String strConstructionTypeDropdownXpath)
			throws Throwable {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strConstructionTypeDropdownXpath, 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strConstructionTypeDropdownXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strConstructionTypeDropdownXpath), methodeName);
	}

	public static WebElement  get_ListViewAttributeDropdown(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_ColorVariant(int i, int j) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList") + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("PLP.GridView.ColorVariantSection.OtherColorVariantList")
				+ "[" + j + "]";
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_HighlightDifferenceToggleBtn(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_Share() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.Share"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.Share")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.Share")), methodeName);
	}

	public static void click_CopyLink() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.Share.CopyLink"), 5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.Share.CopyLink")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.Share.CopyLink")), methodeName);
	}

}
