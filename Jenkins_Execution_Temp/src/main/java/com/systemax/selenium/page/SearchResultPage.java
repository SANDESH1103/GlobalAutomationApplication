package com.systemax.selenium.page;

import java.awt.Font;
import java.text.ParseException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class SearchResultPage  extends BaseClass{


	ITestResult result;
	// ** The logger. */
	// private static final Logger log =
	// LogManager.getLogger(SearchResultPage.java.class.getName());

	// private static final Logger log =
	// LogManager.getLogger(SearchResultPage.java.class.getName());

	// private final CommonMethodsFunctional CommonMethodsFunctional = new
	// CommonMethodsFunctional(driver);

	/** The methodeName. */
	private static String methodeName = "";

	// Font myFont = new Font("Courier", Font.BOLD | Font.ITALIC ,20);
	Font myFont = new Font("Courier", Font.BOLD, 20);

	public static void click_SearchResultAddToCartButton(String strSearchProductGridXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		try {
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strSearchProductGridXpath
							+ PropertyLoader.getInstance().getProperty("SearchResult.AddToCart.Button.Xpath")));

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			CommonMethods.clickElement(getInstance().getDriver(),
					By.xpath(strSearchProductGridXpath
							+ PropertyLoader.getInstance().getProperty("SearchResult.AddToCart.Button.Xpath")),
					methodeName);

		} catch (Throwable e) {

			e.printStackTrace();
		}

	}

	public static void click_SearchedItemName(int i) {
		try {
			Reporter.log("Clicking on Searched Item Name ");

			methodeName = CommonMethods
					.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(), "_", 1);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList") + "[" + i
							+ "]" + PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemNameLink")));

			Thread.sleep(1000);

			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList") + "[" + i
							+ "]" + PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemNameLink")),
					methodeName);

		} catch (Throwable e) {

			e.printStackTrace();
		}

	}

	public static void click_ViewCartCheckOutButton() throws ParseException, InterruptedException {
		int loopCount = 1;
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		// CommonMethods.handleFeedBackSurveyPopup_New();
		String strXpath = PropertyLoader.getInstance().getProperty("SearchResultPage.ViewCart.CheckOut.Button.Xpath");
		try {
			boolean isViewCartcheckoutButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strXpath, 20);
			/** For customizable items UI change _sandesh 20 June 2024 **/
			if (!isViewCartcheckoutButtonPresent)
				strXpath = PropertyLoader.getInstance()
						.getProperty("SearchResultPage.CustomizableItem.ProceedToCart.Button");
			CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(strXpath), 10);
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(strXpath), methodeName);
			isViewCartcheckoutButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strXpath, 5);

			while (isViewCartcheckoutButtonPresent && loopCount < 5) {
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

				try {

					CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
				} catch (ElementClickInterceptedException e) {
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
					CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
				}

				isViewCartcheckoutButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strXpath, 5);
				loopCount++;
			}
		} catch (Exception e) {
			System.out.println(methodeName + " Element not present");
		}

		// boolean is_No_Thanks_Buton_Exist =
		// CommonMethods.isElementPresent(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.No.Thanks.Button")));

	}

	public static void click_AddedCartContinueShoppingButton() throws ParseException, InterruptedException {
		// CommonMethods.handleFeedBackSurveyPopup_New();

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.ViewCart.Continue.Button.Xpath"),
				30);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.ViewCart.Continue.Button.Xpath")),
				methodeName);

	}

	public static WebElement   get_SearchResultPageItemNameElement(String strItemTileXapth) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strItemTileXapth
						+ PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemNameXpath")),
				methodeName);
	}

	public static WebElement   get_SearchResultPageItemKeyElement(String strItemTileXapth) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				strItemTileXapth + PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemKeyXpath")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strItemTileXapth
						+ PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemKeyXpath")),
				methodeName);
	}

	public static WebElement   get_SearchResultPageItemQtyElement(String strItemTileXapth) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				strItemTileXapth + PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemQtyListBox")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strItemTileXapth
						+ PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemQtyListBox")),
				methodeName);
	}

	public static WebElement   get_MiniCartDeliveryInfoElement() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.DeliveryInformationXpath")),
				methodeName);
	}

	public static WebElement   get_MiniCartTaxesInfoElement() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.TaxesInformationXpath")),
				methodeName);
	}

	public static void click_MiniCartWarrantyAddPlanLink() {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.Warranty.AddPlanLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.Warranty.AddPlanLink")),
				methodeName);

	}

	public static void click_MiniCartWarrantyRemovePlanLink() {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.Warranty.RemovePlanLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.Warranty.RemovePlanLink")),
				methodeName);

	}

	public static WebElement   get_MiniCartSubTotalElement() {
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal"), 15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal")), methodeName);
	}

	public static WebElement   get_WarrantyAmountElement(int qty) {

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("SearchResultPage.MiniCart.Warranty.SingleQtyWarrantyAmount"), 15);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("SearchResultPage.MiniCart.Warranty.SingleQtyWarrantyAmount")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		if (qty == 1) {
			return CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("SearchResultPage.MiniCart.Warranty.SingleQtyWarrantyAmount")),
							methodeName);
		} else {
			return CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("SearchResultPage.MiniCart.Warranty.MultipleQtyWarrantyAmount")),
							methodeName);
		}

	}

	public static void click_WishListIcon(int i) throws ParseException, InterruptedException {
		String strXpath = PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList") + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("SearchResultPage.WishlistIcon");
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static void click_ReviewLink(int i) throws ParseException, InterruptedException {
		String strXpath = PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList") + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("SearchResultPage.ReviewLink");
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static void click_WishListCreateListLink() throws ParseException, InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.WishlistSection.CreateListLink"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.WishlistSection.CreateListLink")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.WishlistSection.CreateListLink")),
				methodeName);

	}

	public static void enter_wishListName(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("SearchResultPage.WishlistSection.CreateList.EnterWishListNameTf"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("SearchResultPage.WishlistSection.CreateList.EnterWishListNameTf")));
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("SearchResultPage.WishlistSection.CreateList.EnterWishListNameTf")),
				element, methodeName);
	}

	public static void click_WishListSave() throws ParseException, InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("SearchResultPage.WishlistSection.CreateList.Save"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.WishlistSection.CreateList.Save")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.WishlistSection.CreateList.Save")),
				methodeName);

	}

	public static void click_MiniCartImage() throws ParseException, InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("MiniCart.CartImage"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("MiniCart.CartImage")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("MiniCart.CartImage")), methodeName);

	}

	public static WebElement   get_ReleatedProductAndAddOnGridProductName(int i) {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGridList") + "[" + i + "]";
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath
				+ PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGrid.ProductName"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(strXpath + PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGrid.ProductName")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(
						strXpath + PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGrid.ProductName")),
				methodeName);
	}

	public static WebElement   get_ReleatedProductAndAddOnGridProductKey(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGridList") + "[" + i + "]";
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath
				+ PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGrid.ProductKey"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(strXpath + PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGrid.ProductKey")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGrid.ProductKey")),
				methodeName);
	}

	public static WebElement   get_ReleatedProductAndAddOnGridProductPrice(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGridList") + "[" + i + "]";
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath
				+ PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGrid.ProductPrice"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				strXpath + PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGrid.ProductPrice")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath
						+ PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGrid.ProductPrice")),
				methodeName);
	}

	public static void click_ReleatedProductAndAddOnGridProductAddToCart(int i)
			throws ParseException, InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGridList") + "[" + i + "]";
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath
				+ PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGrid.AddToCart"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGrid.AddToCart")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGrid.AddToCart")),
				methodeName);

	}

	public static WebElement   get_RecommandedProductName() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection");
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath
				+ PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection.ProductName"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				strXpath + PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection.ProductName")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath
						+ PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection.ProductName")),
				methodeName);
	}

	public static WebElement   get_RecommandedProductKey() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection");
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath
				+ PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection.ProductKey"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				strXpath + PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection.ProductKey")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath
						+ PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection.ProductKey")),
				methodeName);
	}

	public static WebElement   get_RecommandedProductPrice() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection");
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + strXpath
						+ PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection.ProductPrice"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				strXpath + PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection.ProductPrice")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath
						+ PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection.ProductPrice")),
				methodeName);
	}

	public static void click_RecommandedProductAddToCart() throws ParseException, InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath
				+ PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection.AddToCart"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				strXpath + PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection.AddToCart")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(strXpath
						+ PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection.AddToCart")),
				methodeName);

	}

	public static void click_GridView() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.GridViewTab")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.GridViewTab")), methodeName);
	}

	public static void click_ListView() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.ListViewTab")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.ListViewTab")), methodeName);
	}

	public static void click_PaginationNextButton() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.PaginationNextButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.PaginationNextButton")),
				methodeName);
	}

	public static void click_LeftNavigationFilterGridArrow(int i) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String xpath = PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FiltersList") + "["
				+ (i + 1) + "]"
				+ PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FilterNameGrid")
				+ PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.Grid.Arrow");

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + xpath, 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(xpath), methodeName);
	}

	public static void click_LeftNavigationFilterViewAll(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String xpath = PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FiltersList") + "["
				+ (i + 1) + "]"
				+ PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FilterNameGrid")
				+ PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FilterAttributeGrid")
				+ PropertyLoader.getInstance()
						.getProperty("SearchResultPage.LeftFilters.FilterAttributeGrid.ViewAllLink");

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + xpath, 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(xpath), methodeName);
	}

	public static void checkBox_attributeValue(String attributeValue, int i, int j) {
		try {

			String xapth = PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FiltersList") + "["
					+ (i + 1) + "]"
					+ PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FilterNameGrid")
					+ PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FilterAttributeGrid")
					+ PropertyLoader.getInstance()
							.getProperty("SearchResultPage.LeftFilters.FilterAttributeGrid.AttributeNameList")
					+ "[" + j + "]" + PropertyLoader.getInstance()
							.getProperty("SearchResultPage.LeftFilters.FilterAttributeGrid.AttributeCheckbox");

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xapth));

			CommonMethods.selectCheckBoxElement(getInstance().getDriver(), By.xpath(xapth), attributeValue);

		} catch (Exception e) {
			System.out.println("Attrbute value checkbox not present");
		}
	}

	public static WebElement   get_AttributeValue(int i, int j) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String attributeXpath = PropertyLoader.getInstance()
				.getProperty("SearchResultPage.LeftFilters.FilterAttributeGrid.AttributeName");
		String xpath = PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FiltersList") + "["
				+ (i + 1) + "]"
				+ PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FilterNameGrid")
				+ PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FilterAttributeGrid")
				+ PropertyLoader.getInstance().getProperty(
						"SearchResultPage.LeftFilters.FilterAttributeGrid.AttributeNameList")
				+ "[" + j + "]";

		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + xpath + PropertyLoader.getInstance()
						.getProperty("SearchResultPage.LeftFilters.FilterAttributeGrid.PriceAttributeName"),
				1);
		if (isElementPresent) {
			attributeXpath = PropertyLoader.getInstance()
					.getProperty("SearchResultPage.LeftFilters.FilterAttributeGrid.PriceAttributeName");
		}

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath + attributeXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(xpath + attributeXpath), methodeName);
	}

	public static WebElement   get_SearchedOutOfStockItemPrice(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				strXpath + PropertyLoader.getInstance().getProperty("SearchResultPage.SearchedOutOfStockItemPrice")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath
						+ PropertyLoader.getInstance().getProperty("SearchResultPage.SearchedOutOfStockItemPrice")),
				methodeName);
	}

	public static WebElement   get_ItemPrice(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("SearchResultPage.ItemPrice")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("SearchResultPage.ItemPrice")),
				methodeName);
	}

	public static WebElement   get_SearchedPkgedItemSingleQty(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				strXpath + PropertyLoader.getInstance().getProperty("SearchResultPage.SearchedPkgedItemSingleQty")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath
						+ PropertyLoader.getInstance().getProperty("SearchResultPage.SearchedPkgedItemSingleQty")),
				methodeName);
	}

	public static WebElement   get_ShippingDaysInfo(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("SearchResultPage.ProductShippingDaysInfo")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("SearchResultPage.ProductShippingDaysInfo")),
				methodeName);

	}

	public static WebElement   get_HeroSectionAttributeName(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList") + "[" + i + "]"
						+ PropertyLoader.getInstance()
								.getProperty("SearchResultPage.ProductHeroAttributeSection.AttributeName")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList") + "[" + i + "]"
						+ PropertyLoader.getInstance()
								.getProperty("SearchResultPage.ProductHeroAttributeSection.AttributeName")),
				methodeName);
	}

	public static WebElement   get_HeroSectionAttributeValue(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList") + "[" + i + "]"
						+ PropertyLoader.getInstance()
								.getProperty("SearchResultPage.ProductHeroAttributeSection.AttributeValue")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList") + "[" + i + "]"
						+ PropertyLoader.getInstance()
								.getProperty("SearchResultPage.ProductHeroAttributeSection.AttributeValue")),
				methodeName);
	}

	public static void click_SortByListBox() throws Throwable {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.SortByListBox")));
		// if (ConstantMain.Is_CA_Locale) {
		// // ***Canada popup
		// CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
		// }

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.SortByListBox")), methodeName);
	}

	public static WebElement   get_SortByListBoxElements(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.SortByListBoxElemetnsPre") + "[" + i
						+ "]"
						+ PropertyLoader.getInstance().getProperty("SearchResultPage.SortByListBoxElemetnsPost")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.SortByListBoxElemetnsPre") + "[" + i
						+ "]" + PropertyLoader.getInstance().getProperty("SearchResultPage.SortByListBoxElemetnsPost")),
				methodeName);
	}

	public static void click_SortByListBoxElements(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.SortByListBoxElemetnsPre") + "[" + i
						+ "]"
						+ PropertyLoader.getInstance().getProperty("SearchResultPage.SortByListBoxElemetnsPost")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.SortByListBoxElemetnsPre") + "[" + i
						+ "]" + PropertyLoader.getInstance().getProperty("SearchResultPage.SortByListBoxElemetnsPost")),
				methodeName);
	}

}
