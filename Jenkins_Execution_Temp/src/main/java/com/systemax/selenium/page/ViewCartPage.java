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
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class ViewCartPage extends BaseClass {

	 Actions action = new Actions(getInstance().getDriver());
	 WebDriverWait wait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(30));
	public WebElement element;

	/** The methodeName. */
	private static String methodeName = "";

	public static void click_ViewCartImage() throws Throwable {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"), 20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath")), methodeName);
	}

	public static WebElement   get_CalculateShippingExisitngAmt() throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartSummary.CalculateShippingExisitngAmt"),
				30);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ViewCartPage.viewcartSummary.CalculateShippingExisitngAmt")),
						methodeName);
	}

	public static void click_CalculateShippingLink() throws Throwable {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartSummary.CalculateShippingLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartSummary.CalculateShippingLink")),
				methodeName);
	}

	public static void enter_CalculateShippingZipCode(String element) throws InterruptedException {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("ViewCartPage.viewcartSummary.CalculateShippingZipCodeTextbox")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("ViewCartPage.viewcartSummary.CalculateShippingZipCodeTextbox")),
				element, methodeName);

	}

	public static void click_EstimateShippingText() throws Throwable {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartSummary.EstimateShippingTextXpath")),
				methodeName);
	}

	public static void click_CalculateShippingGetshippingcostButton() throws Throwable {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("ViewCartPage.viewcartSummary.CalculateShippingGetshippingcostButton")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("ViewCartPage.viewcartSummary.CalculateShippingGetshippingcostButton")),
				methodeName);
	}

	public static void checkBox_ResidentialAddress() throws ParseException {
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("ViewCartPage.viewcartSummary.CalculateShippingResidentialAddCheckBox"),
						20);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("ViewCartPage.viewcartSummary.CalculateShippingResidentialAddCheckBox")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("ViewCartPage.viewcartSummary.CalculateShippingResidentialAddCheckBox")),
				methodeName);
	}

	public static void radio_ShippingMethods(String rdoOption) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		Reporter.log("Selecting '" + rdoOption + "' button...");

		if (rdoOption.equalsIgnoreCase("GROUND")) {
			CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("ViewCartPage.viewcartSummary.CalculateShippingShipping_GROUND")),
					methodeName);
		} else if (rdoOption.equalsIgnoreCase("SECONDDAY")) {
			CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("ViewCartPage.viewcartSummary.CalculateShippingShipping_SECONDDAY")),
					methodeName);
		} else if (rdoOption.equalsIgnoreCase("NEXTDAYAIR")) {
			CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("ViewCartPage.viewcartSummary.CalculateShippingShipping_NXTDAYAIR"),
							2);
			CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("ViewCartPage.viewcartSummary.CalculateShippingShipping_NXTDAYAIR")),
					methodeName);
		}

		Reporter.log("'" + rdoOption + "' button Selected");
	}

	public static void click_PromoCodeLink() throws Throwable {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartSummary.PromoCodeLink")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartSummary.PromoCodeLink")),
				methodeName);
	}

	public static void enter_PromoCode(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartSummary.PromoCodeLink")),
				element, methodeName);
	}

	public static WebElement get_PromoCodeAppliedLable() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCart_PostPromoLable"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCart_PostPromoLable")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCart_PostPromoLable")), methodeName);

	}

	public static void Select_ViewCartQuantityAtViewCart(String elementListBox, String preElementItem,
			String postElementItem, int selectItem) throws Throwable {
		CommonMethods.select_ItemFromList(elementListBox, preElementItem, postElementItem, selectItem);
	}

	public static WebElement get_ItemTotal() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ItemTotal"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ItemTotal")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ItemTotal")), methodeName);
	}

	public static WebElement   get_PromoCodeValue() throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.FieldXpathAfterApplyCode"), 10);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.FieldXpathAfterApplyCode")),
				methodeName);
	}

	public static WebElement   get_SubTotal() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.SubTotal"), 10);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SubTotal")), methodeName);
	}

	public static WebElement   get_Total() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.Total")), methodeName);
	}

	public static void click_ApplyButton() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.PromoCodeApplyButton")), methodeName);

	}

	public static void enter_Promocode(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.PromoCodeTextFieldXpath")), element,
				methodeName);
	}

	public static WebElement   get_ItemkeyElement(String strElementXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strElementXpath));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strElementXpath + PropertyLoader.getInstance().getProperty("ViewCartPage.itemKeyXpath")),
				methodeName);
	}

	public static WebElement   get_InvalidFileFormatMsgElement() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuickOrderPage.WrongDocFormatErrorMsg.Xpath")),
				methodeName);
	}

	public static void click_ViewCartMenuBarShareTab() throws ParseException, InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShareTabXpath")), 10);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ShareTabXpath"), 15);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShareTabXpath")), methodeName);

	}

	public static void click_EmailSpecifications() {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShareTab.EmailSpecificationsXpath")),
				10);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShareTab.EmailSpecificationsXpath")),
				methodeName);

	}

	public static void enter_SenderName(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.SenderNameXpath")),
						element, methodeName);
	}

	public static void enter_SenderEmailId(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.SenderEmailXpath")),
				element, methodeName);
	}

	public static void enter_RecipientsName(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.RecipientsNameXpath")),
				element, methodeName);
	}

	public static void enter_RecipientsEmail(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.RecipientsEmailXpath")),
				element, methodeName);
	}

	public static void click_EmailSendButton() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.SendEmailButtonXpath")),
						methodeName);

	}

	public static WebElement   get_MailSendConformationMsgElement() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.mailSendConformationmsgXpath")),
				methodeName);
	}

	public static WebElement   get_SenderNameElement() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ViewCartPage.ShreTab.EmailSpecifictions.SenderNameXpath")),
				methodeName);
	}

	public static WebElement   get_SenderEmailElement() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ViewCartPage.ShreTab.EmailSpecifictions.SenderEmailXpath")),
				methodeName);
	}

	public static WebElement   get_WarrantyAmtPerUnitElement() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.WarrantyPlanAmtPerUnitXpath")));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.WarrantyPlanAmtPerUnitXpath")),
				methodeName);
	}

	public WebElement get_WarrantyAmtElement() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.OrderSummery.WarranryAmt")),
				methodeName);
	}

	public static void click_AddWarrantyPlanLink() throws Throwable {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.WarrantyAddPlanLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.WarrantyAddPlanLink")),
				methodeName);
	}

	public static void click_RemoveWarrantyPlanLink() throws Throwable {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String WarrantyRemoveXpath = PropertyLoader.getInstance()
				.getProperty("ViewCartPage.ShoppingCart.WarrantyRemovePlanLink");

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(WarrantyRemoveXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(WarrantyRemoveXpath), methodeName);
	}

	public static WebElement   get_ExpectedDeliveryMsg() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ExpectedDeliveryMsgXapth")),
				methodeName);
	}

	public static void hover_EstimateShippingTooltip() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.hoverElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ViewCartPage.viewcartSummary.EstimateShippingToolTipXpath")),
						methodeName);
	}

	public static WebElement   get_EstimateShippingToolTipmsg() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance()
				.getProperty("ViewCartPage.viewcartSummary.EstimateShippingToolTipMsgXpathCA");
		boolean isElementpresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 1);
		if (!isElementpresent) {
			strXpath = PropertyLoader.getInstance()
					.getProperty("ViewCartPage.viewcartSummary.EstimateShippingToolTipMsgXpath");
		}

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_FrequencyField() throws Throwable {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.FrequencyField")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.FrequencyField")),
				methodeName);
	}

	public static WebElement   get_ShoppingCartItemName() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemName")), methodeName);
	}

	public static WebElement   get_AutoreOrderFrequency() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.FrequencyField"), 2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.FrequencyField")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.FrequencyField")),
				methodeName);
	}

	public static WebElement get_ShoppingCartItemKey() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemKey")), methodeName);
	}

	public static WebElement   get_ShoppingCartItemQty() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemQty")), methodeName);
	}

	public static WebElement   get_ShoppingCartItemPrice() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemPrice")), methodeName);
	}

	public static WebElement   get_ShoppingCartEstimateDeliveryMsg() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemDeliveryInfo")),
				methodeName);
	}

	public static void click_AddToListBtn() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ShoppingCart.AddToListLink"), 2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.AddToListLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.AddToListLink")), methodeName);
	}

	public static void click_AddToListCreateList() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ShoppingCart.CreateListLink"), 2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.CreateListLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.CreateListLink")), methodeName);
	}

	public static void enter_ListName(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ShoppingCart.CreateListTextBox"), 2);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.CreateListTextBox")), element,
				methodeName);
	}

	public static void click_ListSaveBtn() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ShoppingCart.AddToList.SaveButton"), 2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.AddToList.SaveButton")));
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.AddToList.SaveButton")), methodeName);

	}

	public static WebElement   get_ItemAddedToListMsg() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemAddedToListMsg"),
				10);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemAddedToListMsg")),
				methodeName);
	}

	public static void click_SiginSucessfullGridCloseIcon() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.SignInSucessMsgGridCloseIcon"),
				2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.SignInSucessMsgGridCloseIcon")));
		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.SignInSucessMsgGridCloseIcon")),
				methodeName);

	}

	public static void click_ShopNow() throws Throwable {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCart.ShopNowButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCart.ShopNowButton")),
				methodeName);
	}

	public static WebElement   get_CartSummeryDiscounts(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ViewCartPage.OrderSummery.DiscountsList") + "[" + i + "]",
				10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.OrderSummery.DiscountsList")));
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ViewCartPage.OrderSummery.DiscountsList") + "[" + i + "]"),
				methodeName);
	}

	public static void click_ViewShoppingCartGetQuoteButton() {
		try {
			// Thread.sleep(5000);
			// *****************sandy changes for thread.sleep
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			CommonMethods.waitTillElementClickable(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.GetQuote.Button.Xpath")), 30);
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.GetQuote.Button.Xpath"), 30);
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.GetQuote.Button.Xpath")));

			methodeName = CommonMethods
					.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(), "_", 1);

			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.GetQuote.Button.Xpath")),
					methodeName);

		} catch (Throwable e) {

			e.printStackTrace();
		}

	}

	public static  void click_ViewShoppingCartCheckOutButton() {
		try {
			Thread.sleep(1000);
			methodeName = CommonMethods
					.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(), "_", 1);

			// CommonMethods.handleFeedBackSurveyPopup_New();
			CommonMethods.waitTillElementClickable(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.CheckOut.Button.Xpath")), 30);

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.CheckOut.Button.Xpath"), 10);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.CheckOut.Button.Xpath")));

			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.CheckOut.Button.Xpath")),
					methodeName);

		} catch (Throwable e) {
			e.printStackTrace();
		}
	}

	public static WebElement   get_ShoppingCartItemName(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath
				+ PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ProductName"), 15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ProductName")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ProductName")),
				methodeName);
	}

	public static WebElement   get_ShoppingCartItemKey(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ProductKey")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ProductKey")),
				methodeName);
	}

	public static WebElement   get_ShoppingCartItemQty(String strXpath) throws ParseException {
		try {
			methodeName = CommonMethods
					.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(), "_", 1);
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath
					+ PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ProductQty"), 10);
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
					strXpath + PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ProductQty")));

		} catch (Exception e) {
			System.out.println("Element not present");
		}

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ProductQty")),
				methodeName);
	}

	public static WebElement   get_ShoppingCartItemPrice(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(strXpath + PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ProductPrice")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ProductPrice")),
				methodeName);
	}

	public static WebElement   get_ShoppingCartItemPerUnitPrice(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				strXpath + PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemPricePerUnit")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath
						+ PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemPricePerUnit")),
				methodeName);
	}

	public static void click_SelectLengthUparrow() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.SelectLength.LengthtextBox.Uparrow"),
				1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SelectLength.LengthtextBox.Uparrow")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SelectLength.LengthtextBox.Uparrow")),
				methodeName);

	}

	public static void click_SelectLengthDownarrow() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("ViewCartPage.SelectLength.LengthtextBox.Downarrow"),
				1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SelectLength.LengthtextBox.Downarrow")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SelectLength.LengthtextBox.Downarrow")),
				methodeName);

	}

	public static WebElement   get_CustomcutItemLengthTextbox() throws InterruptedException {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SelectLength.LengthtextBox")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SelectLength.LengthtextBox")), "");

	}

	public static void click_ShareItWithMembers() {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ViewCartPage.ShareTab.ShareItWithMemberOptionsXpath")), 10);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShareTab.ShareItWithMemberOptionsXpath")),
				methodeName);

	}

	public static WebElement   get_ShareMemberEmailId(int i) throws InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShreTab.ShareItWithMembers.MembersList")
						+ "[" + i + "]" + PropertyLoader.getInstance()
								.getProperty("ViewCartPage.ShreTab.ShareItWithMembers.MemberEmailId")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShreTab.ShareItWithMembers.MembersList")
						+ "[" + i + "]" + PropertyLoader.getInstance()
								.getProperty("ViewCartPage.ShreTab.ShareItWithMembers.MemberEmailId")),
				"");

	}

	public static void click_ShareItWithMembersShareLink(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShreTab.ShareItWithMembers.MembersList")
						+ "[" + i + "]" + PropertyLoader.getInstance()
								.getProperty("ViewCartPage.ShreTab.ShareItWithMembers.ShareLink")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("ViewCartPage.ShreTab.ShareItWithMembers.MembersList")
								+ "[" + i + "]"
								+ PropertyLoader.getInstance()
										.getProperty("ViewCartPage.ShreTab.ShareItWithMembers.ShareLink")),
				methodeName);

	}

	// public static void enter_CompanyMemberEmailId(String strEmailID) throws
	// ParseException {
	// methodeName =
	// CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
	// "_", 1);
	// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" +
	// PropertyLoader.getInstance()
	// .getProperty("ViewCartPage.ShreTab.ShareItWithMembers.SearchCompanymembersTf"),
	// 2);
	//
	// CommonMethods.enterText(getInstance().getDriver(),
	// By.xpath(PropertyLoader.getInstance()
	// .getProperty("ViewCartPage.ShreTab.ShareItWithMembers.SearchCompanymembersTf")),
	// strEmailID, methodeName);
	// }

	public static void click_ShareItWithMembersSearchButton() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("ViewCartPage.ShreTab.ShareItWithMembers.SearchCompanymembers.SearchButton")),
				methodeName);

	}

	public static WebElement   get_SearchCompanyMemberTf() throws InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("ViewCartPage.ShreTab.ShareItWithMembers.SearchCompanymembersTf")));

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ViewCartPage.ShreTab.ShareItWithMembers.SearchCompanymembersTf")),
						methodeName);

	}

	public static WebElement   get_ItemPrice() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemPrice")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemPrice")), methodeName);
	}

	public static WebElement   get_ItemQty() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartQtyListBox")), methodeName);
	}

	public static WebElement   get_ItemQty_New() throws ParseException, InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.SingleItemQty"),
		// 20);
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.SingleItemQty")));
		//
		// return CommonMethods.getElement(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.SingleItemQty")),
		// methodeName);

		String strXpath = PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.SingleItemQty");

		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 1);
		if (!isElementPresent) {
			strXpath = PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.QtyTextField");
		}
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_ViewCartMenuBarPrintTab() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		// CommonMethods.waitTillElementClickable(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.PrintTab")),
		// 10);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.PrintTab"), 15);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.PrintTab")), methodeName);

	}

	public static WebElement   get_SaveForLaterItemKey(int i) throws InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SavedForLaterGridArray") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("ViewCartPage.SavedForLaterGridArray.ItemKey")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SavedForLaterGridArray") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("ViewCartPage.SavedForLaterGridArray.ItemKey")),
				"");

	}

	public static WebElement   get_StateRestrictedItemMsg(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.StateRestrictedMsg")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.StateRestrictedMsg")),
				methodeName);
	}

	public static void click_BackToShopping() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.BackToShoppingLink"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.BackToShoppingLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.BackToShoppingLink")),
				methodeName);
	}

	public static void click_NewProducts() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.EmptyCart.NewproductsLink"), 20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.EmptyCart.NewproductsLink")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.EmptyCart.NewproductsLink")),
				methodeName);
	}

}
