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

public class HomePage extends BaseClass {

	Actions action = new Actions(getInstance().getDriver());
	 WebDriverWait wait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(30));
	public static WebElement element;

	/** The methodeName. */
	private static String methodeName = "";

	public static void enter_SearchBarTextBox(String searchItems) throws Throwable {

		// CommonMethods.handleFeedBackSurveyPopup_New();
		CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Home.Search.Textbox.Xpath")), 20);
		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("Home.Search.Textbox.Xpath"),
		// 5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Home.Search.Textbox.Xpath")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance().getProperty("Home.Search.Textbox.Xpath")))
				.clear();
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Home.Search.Textbox.Xpath")), searchItems,
				methodeName);

	}

	public static void click_SearchBarButton() {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Home.Search.Button.Xpath")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Home.Search.Button.Xpath")), methodeName);

	}

	public static void click_GlobalLogo() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		String strXpath = PropertyLoader.getInstance().getProperty("homepage_headerlogo_xpath");

		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 2);
		if (!isElementPresent) {
			strXpath = PropertyLoader.getInstance().getProperty("OrderConfirmationPage.GlobalLogo");
		}

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static void click_ViewQuotes() {
		// *****************sandy changes for thread.sleep
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.QuickAccess.ViewQuotes")), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.QuickAccess.ViewQuotes")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.QuickAccess.ViewQuotes")), methodeName);

	}

	public static void click_ClearanceWidgetViewAll() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.ClearanceWidgets.ViewAllink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.ClearanceWidgets.ViewAllink")),
				methodeName);

	}

	public static WebElement get_StaticNewsLetterEnterMailIdTextBox() throws Throwable {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("HomePage.StaticNewsletterSubscriptionGrid.EnterMailidTextBox")));
		// CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("HomePage.StaticNewsletterSubscriptionGrid.EnterMailidTextBox")),
						methodeName);
	}

	public static void enter_StaticnewsletterEmailid(String searchItems) throws Throwable {
		String strXpath = "";
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		// if (ConstantMain.Is_CA_Locale) {
		// strXpath = PropertyLoader.getInstance()
		// .getProperty("HomePage.StaticNewsletterSubscriptionGrid.EnterMailidTextBoxCA");
		// } else {
		strXpath = PropertyLoader.getInstance()
				.getProperty("HomePage.StaticNewsletterSubscriptionGrid.EnterMailidTextBox");
		// }
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		getInstance().getDriver().findElement(By.xpath(strXpath)).clear();
		CommonMethods.enterText(getInstance().getDriver(), By.xpath(strXpath), searchItems, methodeName);

	}

	public static void click_StaticNewsletterSubscribe() {

		String strXpath = "";
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		// if (ConstantMain.Is_CA_Locale) {
		// strXpath = PropertyLoader.getInstance()
		// .getProperty("HomePage.StaticNewsletterSubscriptionGrid.SubscribeButtonCA");
		// } else {
		strXpath = PropertyLoader.getInstance()
				.getProperty("HomePage.StaticNewsletterSubscriptionGrid.SubscribeButton");
		// }
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(strXpath), 15);
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(strXpath));
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static WebElement get_StaticNewsletterInvalidEmailidMessage() {
		String strXpath = "";
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		// if (ConstantMain.Is_CA_Locale) {
		// strXpath = PropertyLoader.getInstance()
		// .getProperty("HomePage.StaticNewsletterSubscriptionGrid.EnterMailidTextBox.InvalidmailmsgCA");
		// } else {
		strXpath = PropertyLoader.getInstance()
				.getProperty("HomePage.StaticNewsletterSubscriptionGrid.EnterMailidTextBox.Invalidmailmsg");
		// }

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_StickyNewsletterSubscribe() {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("HomePage.StickyNewsletterSubscriptionGrid.Subcribebutton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("HomePage.StickyNewsletterSubscriptionGrid.Subcribebutton")),
				methodeName);

	}

	public static void click_StickyNewsletterNothanks() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("HomePage.StickyNewsletterSubscriptionGrid.Nothanksbutton")),
				methodeName);

	}

	public static WebElement get_StickynewsletterEntermailidTextBox() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("HomePage.StickyNewsletterSubscriptionGrid.Subscribe.EmailIdTextBox")),
				methodeName);
	}

	public static void click_StickyNewsletterEmailIdWindowCloseicon() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("HomePage.StickyNewsletterSubscriptionGrid.Subscribe.EmailidPopupcloseicon")),
				methodeName);
	}

	public static void enter_StickynewsletterEmailid(String searchItems) throws Throwable {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
				.getProperty("HomePage.StickyNewsletterSubscriptionGrid.Subscribe.EmailIdTextBox"))).clear();
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("HomePage.StickyNewsletterSubscriptionGrid.Subscribe.EmailIdTextBox")),
				searchItems, methodeName);
	}

	public static void click_StickyNewsletterEmailidpopupSubscribe() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"HomePage.StickyNewsletterSubscriptionGrid.Subscribe.EmailIdTextBox.Subscribebutton")),
				methodeName);

	}

	public static WebElement get_SubscriptionSucessMessage() throws ParseException {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Subscriptionsuccesmsg")));

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Subscriptionsuccesmsg"), 30);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Subscriptionsuccesmsg")), methodeName);
	}

	public static WebElement get_StickyNewsletterInvalidEmailidMessage() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"HomePage.StickyNewsletterSubscriptionGrid.SubscribeEnterMailidTextBox.Invalidmailmsg")),
				methodeName);
	}

	public static WebElement get_RecommendedCaresouelProductName(String strXpath, int i) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.ProductTile.ProductName"), 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.ProductTile.ProductName")));

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(strXpath + "[" + i + "]"
								+ PropertyLoader.getInstance()
										.getProperty("HomePage.RecommendedCaresouel.ProductTile.ProductName")),
						methodeName);
	}

	public static WebElement get_RecommendedCaresouelProductKey(String strXpath, int i) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.ProductTile.ProductKey"), 1);

		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(strXpath + "[" + i + "]"
		// +
		// PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.ProductTile.ProductKey")));
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + "[" + i
				+ "]"
				+ PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.ProductTile.ProductKey")));

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(strXpath + "[" + i + "]"
								+ PropertyLoader.getInstance()
										.getProperty("HomePage.RecommendedCaresouel.ProductTile.ProductKey")),
						methodeName);
	}

	public static void click_RecommendedCaresouelHeartIcon(String strCaresouelProductTileXpath, int i)
			throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		String strHeartIconXpath = PropertyLoader.getInstance()
				.getProperty("HomePage.RecommendedCaresouel.WishList.HeartIcon");
		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strCaresouelProductTileXpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
						"HomePage.RecommendedCaresouel.WishList.AlreadyItemAddedHighlightedHeartIconXpath"),
				1);

		if (isElementPresent) {
			strHeartIconXpath = PropertyLoader.getInstance()
					.getProperty("HomePage.RecommendedCaresouel.WishList.AlreadyItemAddedHighlightedHeartIconXpath");
		}

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strCaresouelProductTileXpath + "[" + i + "]" + strHeartIconXpath));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(strCaresouelProductTileXpath + "[" + i + "]" + strHeartIconXpath), methodeName);

	}

	public static void click_RecommendedCaresouelAddToCart(String strCaresouelProductTileXpath, int i)
			throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strCaresouelProductTileXpath + "[" + i + "]" + PropertyLoader.getInstance()
						.getProperty("HomePage.RecommendedCaresouel.ProductTile.AddToCartButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(strCaresouelProductTileXpath + "[" + i + "]"
						+ PropertyLoader.getInstance()
								.getProperty("HomePage.RecommendedCaresouel.ProductTile.AddToCartButton")),
				methodeName);

	}

	public static void click_AddToListCreateList() throws ParseException {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.WishList.CreateListLink")), 10);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.WishList.CreateListLink"), 5);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.WishList.CreateListLink")),
				methodeName);
	}

	public static void enter_ListName(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("HomePage.RecommendedCaresouel.WishList.EnterListNameTextBox")),
				element, methodeName);
	}

	public static void click_ListSaveBtn() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.WishList.SaveButton")),
				methodeName);

	}

	public static WebElement get_ItemAddedToListMsg() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.WishList.ItemAddedToListMsg"),
				10);

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("HomePage.RecommendedCaresouel.WishList.ItemAddedToListMsg")),
						methodeName);
	}

	public static void hover_MegaMenuDeals() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultpage.Deal_TextLink")));

		CommonMethods.hoverElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultpage.Deal_TextLink")), methodeName);
	}

	public static void click_Clearance() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultpage.Clearance_TextLink")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultpage.Clearance_TextLink")), methodeName);
	}

	public static void click_ViewAllLink() throws Exception {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ClearancePage.Browse.ViewAllLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ClearancePage.Browse.ViewAllLink")), methodeName);

	}

	public static WebElement get_PrimeCategoryFilterCount(int i) throws ParseException {

		String xpath = PropertyLoader.getInstance().getProperty("ClearancePage.Browse.PrimeCategoryLinkList") + "[" + i
				+ "]";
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

	public static void click_SiginSucessfullGridCloseIcon() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("HomePage.RecommendedCaresouel.WishList.SignInSucessMsgGridCloseIcon"), 2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("HomePage.RecommendedCaresouel.WishList.SignInSucessMsgGridCloseIcon")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("HomePage.RecommendedCaresouel.WishList.SignInSucessMsgGridCloseIcon")),
				methodeName);

	}

	public static void click_NewUserSectionSignIn() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Homepage.NewUserSection.SignInbutton"), 10);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Homepage.NewUserSection.SignInbutton")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Homepage.NewUserSection.SignInbutton")),
				methodeName);

	}

	public static void click_NewUserSectionStartHereLink() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("Homepage.NewUserSection.NewCustomer.StartHereLink"),
				2);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("Homepage.NewUserSection.NewCustomer.StartHereLink")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Homepage.NewUserSection.NewCustomer.StartHereLink")),
				methodeName);

	}

	public static void click_DealsFreeShopping() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Homepage.Deals.FreeShippingLink")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Homepage.Deals.FreeShippingLink")), methodeName);
	}

	public static void click_DealsSeationalDealsOrPromotions() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Homepage.Deals.SeasonalDealsOrPromotionalLink")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Homepage.Deals.SeasonalDealsOrPromotionalLink")),
				methodeName);
	}

	public static void click_NewProducts() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.NewProductsLink")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.NewProductsLink")), methodeName);
	}

	public static void click_QuickAcessOrderHistory() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.QuickAccess.OrderHistoryLink")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.QuickAccess.OrderHistoryLink")),
				methodeName);
	}

	public static void click_QuickAcessViewQuotes() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.QuickAccess.ViewQuotesLink")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.QuickAccess.ViewQuotesLink")), methodeName);
	}

	public static void click_QuickAcessViewLists() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.QuickAccess.ViewListsLink")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.QuickAccess.ViewListsLink")), methodeName);
	}

	public static void click_QuiickAcessWriteAReview() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.QuickAccess.WriteAReviewLink")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.QuickAccess.WriteAReviewLink")),
				methodeName);
	}

	public static void click_TrackOrder() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.TrackOrderLink"), 20);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.TrackOrderLink")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.TrackOrderLink")), methodeName);
	}

	public static void click_FindMyOrder() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.TrackOrder.FindMyOrder")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.TrackOrder.FindMyOrder")), methodeName);
	}

	public static void enter_OrderOrPONumber(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.TrackOrder.OrderOrPONumberTf"), 20);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.TrackOrder.OrderOrPONumberTf")), element,
				methodeName);
	}

	public static void enter_BillToOrShipToZipCode(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.TrackOrder.BillToOrShipToZipCodeTf"),
				20);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.TrackOrder.BillToOrShipToZipCodeTf")),
				element, methodeName);
	}

	public static void click_TrackOrderDetailsDownload() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.TrackOrder.OrderDetails.Download")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.TrackOrder.OrderDetails.Download")),
				methodeName);
	}

	public static void click_WeAreOnline() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("WeAreOnline")));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty("WeAreOnline")),
				methodeName);
	}

	public static void click_BeginConversation() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("BegainConversation")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("BegainConversation")), methodeName);
	}

	public static void click_ChatBotOrderStatus() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderStatus")));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty("OrderStatus")),
				methodeName);
	}

	public static void click_ChatBotOrderNumber() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderNumber")));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty("OrderNumber")),
				methodeName);
	}

}
