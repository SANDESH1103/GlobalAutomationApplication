package com.systemax.selenium.page;

import java.text.ParseException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class AccountManagementPage  extends BaseClass{
	
	 
	/** The methodeName. */
	private static String methodeName = "";

	public static void click_ShippingAddressLink() throws ParseException, InterruptedException {

		Thread.sleep(5000);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.ShippingAddressLink")), 30);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemant.AccountDetailsLink"), 50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.ShippingAddressLink")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.ShippingAddressLink")),
				methodeName);
	}

	public static void click_AccountDetailsLink() throws ParseException {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.AccountDetailsLink")), 30);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemant.AccountDetailsLink"), 50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.AccountDetailsLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.AccountDetailsLink")),
				methodeName);
	}

	public static void click_NewAddressLink() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemant.ShippingAddressNewAddressLink"),
				50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.ShippingAddressNewAddressLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.ShippingAddressNewAddressLink")),
				methodeName);
	}

	// public static void enter_ListName(String element) {
	// methodeName =
	// CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
	// "_", 1);
	// CommonMethods
	// .enterText(driver,
	// By.xpath(PropertyLoader.getInstance()
	// .getProperty("Products.ProducutDetailsPage.AddToList_NewList_TextBox")),
	// element, methodeName);
	// }

	public  static void click_ListSaveBtn() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToList_SaveButton")),
				methodeName);
	}

	public  static void click_PaymentOptionLink() throws ParseException, InterruptedException {

		// new WebdriverWait(driver,
		// Duration.ofSeconds(20)).until(ExpectedConditions.elementToBeClickable(
		// By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPaymentOptionLink"))));
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPaymentOptionLink")), 50);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemantPaymentOptionLink"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPaymentOptionLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPaymentOptionLink")), methodeName);
	}

	public  static void click_NewCreditCardLink() throws ParseException {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.PaymentOptionNewCreditCardLink")),
				30);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				PropertyLoader.getInstance().getProperty("accountManagemant.PaymentOptionNewCreditCardLink"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.PaymentOptionNewCreditCardLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.PaymentOptionNewCreditCardLink")),
				methodeName);
	}

	public  static void enter_CreditCardNumber(String cardNumber) {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber")),
				cardNumber, methodeName);
	}

	public  static void enter_AddressLine1(String elememnt) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.AddressLin1")),
				elememnt, methodeName);
	}

	public  static void enter_AddressLine2(String elememnt) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.AddressLin2")),
				elememnt, methodeName);
	}

	public  static void enter_ZipCode(String elememnt) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.ZipCode")), elememnt,
				methodeName);
	}

	public  static void enter_CardHolderName(String cardHolderName) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCHolderName")),
				cardHolderName, methodeName);
	}

	public  static void checkBox_SetAsDefaultPaymentMethod() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String checkBoxSetAsDefaultPaymentMethodxpath = PropertyLoader.getInstance()
				.getProperty("accountManagemantPage.Payments.SameAsDefaultPaymentMethod");
		try {
			if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + checkBoxSetAsDefaultPaymentMethodxpath, 1)) {

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(checkBoxSetAsDefaultPaymentMethodxpath));

				CommonMethods.selectCheckBoxElement(getInstance().getDriver(), By.xpath(checkBoxSetAsDefaultPaymentMethodxpath),
						methodeName);
			} else {
				System.out.println("Check box SetAsDefaultPaymentMethod doesn't found");
			}

		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public  static void checkBox_SetAsDefaultPaymentMethod_N24(boolean flagSetAsDefaultPayMethod) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strCheckedCheckboxXpath = PropertyLoader.getInstance()
				.getProperty("accountManagemantPage.Payments.SameAsDefaultPaymentMethodChecked");
		String strCheckboxXpath = PropertyLoader.getInstance()
				.getProperty("accountManagemantPage.Payments.SameAsDefaultPaymentMethod");
		boolean isCheckboxchecked = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strCheckedCheckboxXpath, 1);

		if (isCheckboxchecked) {
			strCheckboxXpath = strCheckedCheckboxXpath;
		}
		try {
			if (flagSetAsDefaultPayMethod) {

				if (!isCheckboxchecked) {
					Reporter.log("Check -> 'Set as default payment method' Checkbox");
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strCheckboxXpath));
					CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strCheckboxXpath), methodeName);

				}
			} else {
				if (isCheckboxchecked) {
					Reporter.log("Uncheck -> 'Save CC For Future Use' Checkbox");
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strCheckboxXpath));
					CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strCheckboxXpath), methodeName);

				}
			}

		} catch (Exception e) {
			System.out.println("Element not present");

			e.printStackTrace();
		}
	}

	public  static void click_UserSuggestedButton() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.UserSuggestedButton")),
				methodeName);
	}

	public  static void click_KeepThisAddressButton() throws ParseException {

		if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.KeepThisAddressButton"),
				2)) {

			methodeName = CommonMethods
					.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(), "_", 1);

			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.KeepThisAddressButton")),
					methodeName);
		} else {
			System.out.println("Button doesn't exist");
		}
	}

	public  static void click_SaveDetailsButton() throws ParseException {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.SaveDetails")));

		if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.SaveDetails"),
				1)) {
			methodeName = CommonMethods
					.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(), "_", 1);
			CommonMethods.clickElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.SaveDetails")),
					methodeName);
		} else {
			System.out.println("Button doesn't exist");
		}
	}

	public static  WebElement get_AccountNumberText() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemant.AccountNumberText"), 20);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.AccountNumberText")), methodeName);
	}

	public  static void click_OrderHistoryLink() throws ParseException {

		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.OrderHistoryLink")), 30);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemant.OrderHistoryLink"), 50);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.OrderHistoryLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.OrderHistoryLink")), methodeName);
	}

	public  static void click_MyAccountLink() {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.Popup.MyAccountLink")), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.Popup.MyAccountLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.Popup.MyAccountLink")),
				methodeName);
	}

	public  static void click_MyOrdersLink() {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.Popup.MyOrdersLink")), 30);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.Popup.MyOrdersLink")),
				methodeName);
	}

	public  static void click_ShoppingListLink() {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.Popup.ShoppingListLink")), 30);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.Popup.ShoppingListLink")),
				methodeName);
	}

	public  static void click_BrowseHistoryLink() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.Popup.BrowseHistoryLink")), 30);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.Popup.BrowseHistoryLink")),
				methodeName);
	}

	public  static void click_InvoicesLink() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.Popup.InvoicesLink")), 30);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.Popup.InvoicesLink")),
				methodeName);
	}

	public  static void click_QuotesLink() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.Popup.QuotesLink")), 30);

		// ****This is temporary change to handle chat window popup by _Sandesh
		// 29feb2024
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemant.Popup.QuotesLink")), methodeName);
	}

	public static  WebElement get_ShippingAddressNameElement(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public  static void click_EditIcon(String strXpath) {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(strXpath
						+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Editiconxpath")),
				30);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(strXpath
						+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Editiconxpath")),
				methodeName);
	}

	public  static void click_UseAsDefaultLink(String strXpath) {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.UseAsDefaultCardLink")), 30);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(strXpath
				+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.UseAsDefaultCardLink")),
				methodeName);
	}

	public static WebElement get_DefaultCreditCard() throws ParseException {
		// CommonMethods.waitTillElementClickable(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Editiconxpath")),
		// 30);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPre") + "[1]"
						+ PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPost")),
				30);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPre")
						+ "[1]"
						+ PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPost")),
				methodeName);
	}

	public static void click_DeleteIcon(String strXpath) throws InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Deleteiconxpath")),
				30);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(strXpath
						+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Deleteiconxpath")),
				methodeName);

	}

	public static void click_DeleteShippingAddressConformationButton() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.waitTillElementClickable(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageAccount.DeleteRecordConformationButtonxpath")),
						30);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.DeleteRecordConformationButtonxpath")),
				methodeName);

	}

	public static void click_DeleteShippingAddressConformationButton(String strXpath) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(strXpath), 30);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static void enter_CurrentPassword(String element) throws InterruptedException, ParseException {
		Thread.sleep(1000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ChangePassword_CurrentPasswordTextField"), 20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ChangePassword_CurrentPasswordTextField")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ChangePassword_CurrentPasswordTextField")), element,
				methodeName);

	}

	public static void enter_NewPassword(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ChangePassword_NewPasswordTextField")), element,
				methodeName);

	}

	public static void enter_ReEnterPassword(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ChangePassword_ReenterPasswordTextField")), element,
				methodeName);

		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ChangePassword_ReenterPasswordTextField")), Keys.TAB,
				methodeName);

	}

	public static void click_saveDetailsButton() {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ChangePassword_SubmitPasswordButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ChangePassword_SubmitPasswordButton")), methodeName);

	}

	public static void click_EditShoppingListIcon(String strXpath) {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(strXpath
						+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Editiconxpath")),
				methodeName);

	}

	public static WebElement get_ShoppingListNameElement(String strXpath) throws Exception {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), By.xpath(strXpath));
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

public static WebElement   get_ShoppingListNameTextFieldElement(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void enter_ShoppingListName(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty(
				"AccountsHomePage.ManageOrders.ShoppingList.ShoppingListName.EditShoppingList.Listnametextfieldxpath")),
				element, methodeName);
	}

	public static void click_ShoppingListSaveChangesButton() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty(
				"AccountsHomePage.ManageOrders.ShoppingList.ShoppingListName.EditShoppingList.Savechangesbuttonxpath")),
				methodeName);

	}

public static WebElement   get_ShoopingListCheckboxElement(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListcheckBoxXpath")),
				methodeName);
	}

public static WebElement   get_NoOfItemsInCombineShoopingListElement(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void checkBox_ShoppingListCheckbox(String strXpath) {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListcheckBoxXpath")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListcheckBoxXpath")),
				methodeName);
	}

	public static void click_CombinedShoppingList() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingList.CombineListXpath")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CombineListXpath")),
						methodeName);

	}

public static WebElement   get_NoOfItemsInShoopingListElement(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

public static WebElement   get_CardHolderNameElement(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

public static WebElement   get_CardNumberElement(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

public static WebElement   get_AddressHolderNameElement(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

public static WebElement   get_ShoopingListNameElement(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

public static WebElement   get_DeleteIconElement(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_DeleteCCConformationButton(String strXpath) {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static String getRandomCardHolderName(String strList, String StrPre, String strPost)
			throws ParseException, InterruptedException {

		String strCardHolderName = "";

		String strCardHolderNameXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardHolderName");
		strCardHolderName = getRandomElementName(strList, StrPre, strPost, strCardHolderNameXpath);

		return strCardHolderName;
	}

	public static String getRandomShoopingListName(String strList, String StrPre, String strPost)
			throws ParseException, InterruptedException {

		String strShoopingListName = "";

		String strShoopingListNameXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");
		strShoopingListName = getRandomElementName(strList, StrPre, strPost, strShoopingListNameXpath);

		return strShoopingListName;
	}

	public static String getRandomShippingAddressHolderName(String strList, String StrPre, String strPost)
			throws ParseException, InterruptedException {

		String strShippingAddressHolderName = "";

		String strShippingAddressHolderNameXpath = "";
		strShippingAddressHolderName = getRandomElementName(strList, StrPre, strPost,
				strShippingAddressHolderNameXpath);

		return strShippingAddressHolderName;
	}

	public static String getRandomElementName(String strList, String StrPre, String strPost, String strElementNameXpath)
			throws ParseException, InterruptedException {
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strList, 50);
		List<WebElement> allTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strList));

		String strElementName = "";

		int getRandomNumber = CommonMethods.getRandomInt(1, allTilesList.size());

		String strTileXpath = StrPre + "[" + getRandomNumber + "]" + strPost;

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strTileXpath));

		Thread.sleep(1000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strTileXpath, 1);

		strElementName = get_ElementName(strTileXpath + strElementNameXpath).getText();

		return strElementName;
	}

public static WebElement   get_ElementName(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_ShowMoreButton() {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("accountManagemantPage.RetriveQuotes.ShowMoreButtonXpath")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("accountManagemantPage.RetriveQuotes.ShowMoreButtonXpath")),
				methodeName);
	}

public static WebElement   get_QuoteNumberElement(String xpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(xpath
				+ PropertyLoader.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuoteNumberXpath")),
				methodeName);
	}

	public static void click_AutoReorderLink() {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.AutoReorderLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.AutoReorderLink")),
				methodeName);
	}

	public static void click_AutoReorderSubcriptionsLink() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.AutoReorder.SubcriptionLink"),
				20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.AutoReorder.SubcriptionLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.AutoReorder.SubcriptionLink")),
						methodeName);
	}

public static WebElement   get_SubscribeProductItemKey(String xpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(xpath + PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.AutoReorder.Subcriptions.ItemKey")),
						methodeName);
	}

	public static void click_UserRolesSpendingLimitsLink() throws ParseException, InterruptedException {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink")), 10);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink"), 40);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink")),
						methodeName);
	}

	public static void click_OrderAwaitingApprovalLink() throws ParseException, InterruptedException {

		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApprovalsLink")),
				50);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApprovalsLink"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApprovalsLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApprovalsLink")),
				methodeName);
	}

	public static void click_AwaitingApprovalApprove(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty(
				"AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable") + "[" + i + "]";
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable.ApproveButton"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable.ApproveButton")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable.ApproveButton")),
				methodeName);

	}

	public static void click_OnlineReturnsLink() throws ParseException, InterruptedException {

		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.OnlineReturnsLink")),
				50);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.OnlineReturnsLink"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.OnlineReturnsLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.OnlineReturnsLink")),
				methodeName);

	}

	public static void click_OverviewLink() throws ParseException, InterruptedException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("AccountsHomePage.OverviewLink"), 5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.OverviewLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.OverviewLink")), methodeName);

	}

	public static void click_RetriveQuotesLink() throws ParseException, InterruptedException {

		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.RetriveQuotesLink")),
				10);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.RetriveQuotesLink"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.RetriveQuotesLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.RetriveQuotesLink")),
				methodeName);

	}

	public static void click_LeftMenuInvoicesLink() throws ParseException, InterruptedException {

		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.InvoicesLink")), 50);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.InvoicesLink"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.InvoicesLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.InvoicesLink")),
				methodeName);

	}

	public static void click_LeftMenuShoppingListLink() throws ParseException, InterruptedException {

		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingListsLink")),
				50);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingListsLink"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingListsLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingListsLink")),
				methodeName);

	}

	public static void click_CommunicationAndPrivacyLink() throws ParseException, InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.CommunicationAndPrivacyLink")),
				10);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.CommunicationAndPrivacyLink"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.CommunicationAndPrivacyLink")));

		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageAccount.CommunicationAndPrivacyLink")),
						methodeName);

	}

	public static void click_ViewAccountActivityLink() throws ParseException, InterruptedException {

		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.ViewAccountActivityLink")),
				50);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.ViewAccountActivityLink"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.ViewAccountActivityLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.ViewAccountActivityLink")),
				methodeName);

	}

	public static void click_SavingsAndReportsLink() throws ParseException, InterruptedException {

		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.SavingsAndReportsLink")), 5);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.SavingsAndReportsLink"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.SavingsAndReportsLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.SavingsAndReportsLink")),
				methodeName);

	}

	public static void click_ReturnStatusLink() throws ParseException, InterruptedException {

		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.ReturnStatusLink")),
				10);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.ReturnStatusLink"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.ReturnStatusLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.ReturnStatusLink")),
				methodeName);

	}

	public static void click_RetriveSharedCartsLink() throws ParseException, InterruptedException {

		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.RetriveSharedCartsLink")), 10);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.RetriveSharedCartsLink"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.RetriveSharedCartsLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.RetriveSharedCartsLink")),
				methodeName);

	}

	public static void click_WriteProductReviewLink() throws ParseException, InterruptedException {

		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.AdditionalFeatures.WriteProductReviewsLink")), 10);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.AdditionalFeatures.WriteProductReviewsLink"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.AdditionalFeatures.WriteProductReviewsLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.AdditionalFeatures.WriteProductReviewsLink")),
						methodeName);

	}

	public static void click_SavedArticlesLink() throws ParseException, InterruptedException {

		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.AdditionalFeatures.SavedArticlesLink")), 10);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("AccountsHomePage.AdditionalFeatures.SavedArticlesLink"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.AdditionalFeatures.SavedArticlesLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.AdditionalFeatures.SavedArticlesLink")),
				methodeName);

	}

public static WebElement   get_ManageListProductKey(String xpath, int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(xpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.ProductKey")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(xpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.ProductKey")),
				methodeName);
	}

public static WebElement   get_ManageListProductName(String xpath, int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(xpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.ProductName")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(xpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.ProductName")),
				methodeName);
	}

public static WebElement   get_ManageListProductPrice(String xpath, int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(xpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.ProductPrice")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(xpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.ProductPrice")),
				methodeName);
	}

public static WebElement   get_ManageListProductQty(String strXpath, int i) throws ParseException {

		String qtyTfXpath = PropertyLoader.getInstance().getProperty(
				"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.Qtydropdown");
		if (!(CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strXpath + "[" + i + "]" + qtyTfXpath, 1))) {
			qtyTfXpath = PropertyLoader.getInstance().getProperty(
					"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.QtyCount");
		}

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + "[" + i + "]" + qtyTfXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath + "[" + i + "]" + qtyTfXpath), methodeName);

	}

	public static void click_ManageListAddAllItemsToCart() throws ParseException, InterruptedException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance().getProperty(
				"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.AddItemsToCartButton"), 5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.AddItemsToCartButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty(
				"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.AddItemsToCartButton")),
				methodeName);

	}

	public static void click_ManageListFooterSectionAddAllItemsToCart() throws ParseException, InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance().getProperty(
				"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.FooterSection.AddAllItemsToCartButton"),
				5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.FooterSection.AddAllItemsToCartButton")));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty(
				"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.FooterSection.AddAllItemsToCartButton")),
				methodeName);

	}

	public static void click_ManageListAddToCart(String strXpath, int i) throws ParseException, InterruptedException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strXpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.AddToCartLink"),
				5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.AddToCartLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(strXpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.AddToCartLink")),
				methodeName);

	}

	public static void click_ManageListRemove(String strXpath, int i) throws ParseException, InterruptedException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strXpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.RemoveLink"),
				5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.RemoveLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(strXpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.RemoveLink")),
				methodeName);

	}

	public static void click_CreateNewList() throws ParseException, InterruptedException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewListXpath"), 20);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewListXpath")));
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(PropertyLoader
		// .getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewListXpath")));

		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewListXpath")),
						methodeName);

	}

	public static void enter_ListName(String element) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.EnterListNametf"), 20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.EnterListNametf")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.EnterListNametf")),
				element, methodeName);
	}

	public static void click_CreateListSaveChanges() throws ParseException, InterruptedException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SaveChangesButton"), 20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SaveChangesButton")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SaveChangesButton")),
				methodeName);

	}

	public static void enter_CreditCardExpYear(String expYear) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.ExpYearTextBox");
		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 5);
		if (!isElementPresent) {
			strXpath = PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCYearNew");
		}
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.enterText(getInstance().getDriver(), By.xpath(strXpath), expYear, methodeName);
	}

	public static void click_RetriveSharedListDateDropdown() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("AccountManagemantPage.RetriveSharedCarts.DateDropdown"),
				20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountManagemantPage.RetriveSharedCarts.DateDropdown")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountManagemantPage.RetriveSharedCarts.DateDropdown")),
				methodeName);

	}

	public static void click_FreightCarrierListBox() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.FreightCarrierListBox"),
						20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.ShippingAddress.FreightCarrierListBox")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.FreightCarrierListBox")),
				methodeName);

	}

	public static void enter_FrieghtCarrierAccountNum(String cardNumber) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.FreightCarrier.AccountNumber")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.FreightCarrier.AccountNumber")),
				cardNumber, methodeName);
		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.FreightCarrier.PhoneNumber")),
				Keys.TAB, "");
	}

	public static void enter_FrieghtCarrierPhoneNumber(String cardNumber) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.FreightCarrier.PhoneNumber")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.FreightCarrier.PhoneNumber")),
				cardNumber, methodeName);
	}

	public static void enter_FrieghtCarrierExtension(String cardNumber) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.FreightCarrier.Extension")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.FreightCarrier.Extension")),
				cardNumber, methodeName);
	}

	public static void click_GroundCarrierListBox() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.GroundCarrierListBox"),
						20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.ShippingAddress.GroundCarrierListBox")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.GroundCarrierListBox")),
				methodeName);

	}

	public static void enter_GroundCarrierAccountNum(String cardNumber) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.GroundCarrier.AccountNumber")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.GroundCarrier.AccountNumber")),
				cardNumber, methodeName);
		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.GroundCarrier.PhoneNumber")),
				Keys.TAB, "");
	}

	public static void enter_GroundCarrierPhoneNumber(String cardNumber) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.GroundCarrier.PhoneNumber")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.GroundCarrier.PhoneNumber")),
				cardNumber, methodeName);
	}

	public static void enter_GroundCarrierExtension(String cardNumber) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.GroundCarrier.Extension")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.GroundCarrier.Extension")),
				cardNumber, methodeName);
	}

	public static void click_AccountOverviewViewOrderHistory() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagemantPage.Overview.ViewOrderHistory"),
				50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountManagemantPage.Overview.ViewOrderHistory")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountManagemantPage.Overview.ViewOrderHistory")),
				methodeName);
	}

	public static void click_AccountOverviewQuotesViewAll() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagemantPage.Overview.QuotesViewAll"),
				50);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountManagemantPage.Overview.QuotesViewAll")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountManagemantPage.Overview.QuotesViewAll")),
				methodeName);
	}

	public static void click_AccountOverviewViewOrder(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strTrackOrderTileXpath = PropertyLoader.getInstance()
				.getProperty("AccountManagemantPage.Overview.TrackRecentOrderTileList") + "[" + i + "]";
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strTrackOrderTileXpath
								+ PropertyLoader.getInstance()
										.getProperty("AccountManagemantPage.Overview.TrackRecentOrderTile.ViewOrder"),
						50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strTrackOrderTileXpath + PropertyLoader.getInstance()
						.getProperty("AccountManagemantPage.Overview.TrackRecentOrderTile.ViewOrder")));

		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(strTrackOrderTileXpath + PropertyLoader.getInstance()
								.getProperty("AccountManagemantPage.Overview.TrackRecentOrderTile.ViewOrder")),
						methodeName);
	}

	public static void click_AccountOverviewOrderNumber(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		String strTrackOrderTileXpath = PropertyLoader.getInstance()
				.getProperty("AccountManagemantPage.Overview.TrackRecentOrderTileList") + "[" + i + "]";
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strTrackOrderTileXpath
								+ PropertyLoader.getInstance()
										.getProperty("AccountManagemantPage.Overview.TrackRecentOrderTile.OrderNumber"),
						50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strTrackOrderTileXpath + PropertyLoader.getInstance()
						.getProperty("AccountManagemantPage.Overview.TrackRecentOrderTile.OrderNumber")));

		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(strTrackOrderTileXpath + PropertyLoader.getInstance()
								.getProperty("AccountManagemantPage.Overview.TrackRecentOrderTile.OrderNumber")),
						methodeName);
	}

	public static void click_SendRequest() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagemantPage.Overview.SendRequest"), 20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountManagemantPage.Overview.SendRequest")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountManagemantPage.Overview.SendRequest")),
				methodeName);

	}

	public static void enter_AccountDetailsPrimaryEmailId(String strEmailId) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("AccountManagemantPage.AccountDetails.PrimaryMailId")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("AccountManagemantPage.AccountDetails.PrimaryMailId")),
				strEmailId, methodeName);

	}

	public static void click_SavingsAndReportReports() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab"), 20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab")));

		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab")),
						methodeName);
	}

	public static void click_SavingsAndReportReportsDownload() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab.DownloadButton"), 20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab.DownloadButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab.DownloadButton")),
				methodeName);
	}

	public static void click_SavingsAndReportReportsPrint() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab.PrintButton"),
						20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab.PrintButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab.PrintButton")),
				methodeName);
	}

	public static void click_PayInvoiceOrViewInvoiceHistory() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageAccount.Invoices.PayInvoiceViewInvoiceHistoryBtn"),
						20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.Invoices.PayInvoiceViewInvoiceHistoryBtn")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.Invoices.PayInvoiceViewInvoiceHistoryBtn")),
				methodeName);
	}

public static WebElement   get_AccountHolderName() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("AccountManagemantPage.Overview.AccountHolderName"),
				20);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountManagemantPage.Overview.AccountHolderName")),
				methodeName);
	}

public static WebElement   get_AccountKey() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagemantPage.Overview.Accoutkey"), 20);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountManagemantPage.Overview.Accoutkey")),
				methodeName);
	}

}
