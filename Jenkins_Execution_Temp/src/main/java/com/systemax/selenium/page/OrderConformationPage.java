package com.systemax.selenium.page;

import java.text.ParseException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class OrderConformationPage extends BaseClass {

	/** The methodeName. */
	private static String methodeName = "";

	public static void click_ViewOrderDetails() throws ParseException, InterruptedException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ViewOrderDetailsButton"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ViewOrderDetailsButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ViewOrderDetailsButton")),
				methodeName);

	}

	public static void enter_guestuserPassword(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("GuestUser.CreatePassword.EnterPasswordField")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("GuestUser.CreatePassword.EnterPasswordField")),
				element, methodeName);
	}

	public static void enter_guestuserReEnterPassword(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("GuestUser.CreatePassword.ReEnterPasswordField")),
				element, methodeName);
	}

	public static void click_CreateAccount() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("GuestUser.CreatePassword.CreateAccountbutton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("GuestUser.CreatePassword.CreateAccountbutton")),
				methodeName);

	}

	public static void checkBox_GuestUserSetCCForFutureUse() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("GuestUser.CreatePassword.SaveCCForFutureUseCheckbox"), 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("GuestUser.CreatePassword.SaveCCForFutureUseCheckbox")));

		CommonMethods.selectCheckBoxElement(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("GuestUser.CreatePassword.SaveCCForFutureUseCheckbox")),
				methodeName);

	}

	public static WebElement get_ActiveValidationMsg(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("GuestUser.CreatePassword.ActiveValidationMsg")
						+ "[" + i + "]",
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("GuestUser.CreatePassword.ActiveValidationMsg") + "["
						+ i + "]"));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("GuestUser.CreatePassword.ActiveValidationMsg") + "["
						+ i + "]"),
				methodeName);

	}

	public static WebElement get_PasswordNotMeetReqMsg() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("GuestUser.CreatePassword.PasswordNotMeetRequirementValidationMsg"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("GuestUser.CreatePassword.PasswordNotMeetRequirementValidationMsg")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("GuestUser.CreatePassword.PasswordNotMeetRequirementValidationMsg")),
						methodeName);

	}

	public static void enter_EmailIdTf(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.EmailIdTf"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.EmailIdTf")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.EmailIdTf")), element,
				methodeName);
	}

	public static void enter_MobileNumberTf(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.MobileNumberTf"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.MobileNumberTf")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.MobileNumberTf")), element,
				methodeName);
	}

	public static void click_EmailIdSend() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.EmailId.SendButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.EmailId.SendButton")),
				methodeName);

	}

	public static void click_MobileNumberSend() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.MobileNumber.SendButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.MobileNumber.SendButton")),
				methodeName);

	}

	public static WebElement get_MailSendConformationMsg() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.EmailSendValidationMsg"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.EmailSendValidationMsg")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.EmailSendValidationMsg")),
				methodeName);

	}

	public static WebElement get_UpdatesConformationMsg() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.MobileNumberMsg"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.MobileNumberMsg")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.MobileNumberMsg")),
				methodeName);

	}

	public static WebElement get_ShippingAddress() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ShippingAddress"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ShippingAddress")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ShippingAddress")),
				methodeName);

	}

	public static WebElement get_BillingAddress() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.BillingAddress"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.BillingAddress")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.BillingAddress")),
				methodeName);

	}

	public static WebElement get_PaymentDetails() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.PaymentDetails"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.PaymentDetails")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.PaymentDetails")),
				methodeName);

	}

	public static WebElement get_SummeryItemTotal() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummary.ItemTotal"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummary.ItemTotal")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummary.ItemTotal")),
				methodeName);

	}

	public static WebElement get_SummerySubTotal() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummary.SubTotal"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummary.SubTotal")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummary.SubTotal")),
				methodeName);

	}

	public static WebElement get_SummeryShipping() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummary.Shipping"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummary.Shipping")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummary.Shipping")),
				methodeName);

	}

	public static WebElement get_SummeryEstimatedTax() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummary.EstimatedTax"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummary.EstimatedTax")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummary.EstimatedTax")),
				methodeName);

	}

	public static WebElement get_SummeryTotal() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummary.Total"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummary.Total")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummary.Total")),
				methodeName);

	}

	public static WebElement get_ItemDetailsItemName(String strXpath) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		strXpath = strXpath + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ItemDetails.ItemName");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static WebElement get_ItemDetailsItemQty(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		strXpath = strXpath + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ItemDetails.ItemQty");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static WebElement get_ItemDetailsItemKey(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		strXpath = strXpath + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ItemDetails.ItemKey");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static WebElement get_ItemDetailsItemPrice(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strItemPriceXpath = strXpath
				+ PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ItemDetails.ItemPrice");
		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strItemPriceXpath, 1);
		if (!isElementPresent) {

			strItemPriceXpath = strXpath
					+ PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ItemDetails.ItemPrice1");
		}
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strItemPriceXpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strItemPriceXpath));
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strItemPriceXpath), methodeName);

	}

	public static WebElement get_ItemDetailsItemTotal(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strItemTotalXpath = strXpath
				+ PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ItemDetails.Total");
		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strItemTotalXpath, 1);
		if (!isElementPresent) {

			strItemTotalXpath = strXpath
					+ PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ItemDetails.Total1");
		}
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strItemTotalXpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strItemTotalXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strItemTotalXpath), methodeName);

	}

}
