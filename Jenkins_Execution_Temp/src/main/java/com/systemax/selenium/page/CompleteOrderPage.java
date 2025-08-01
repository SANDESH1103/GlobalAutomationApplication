package com.systemax.selenium.page;

import java.text.ParseException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class CompleteOrderPage extends BaseClass {
	
 Actions action = new Actions(getInstance().getDriver());
	 WebDriverWait wait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(30));
	public static WebElement element;

	/** The methodeName. */
	private static String methodeName = "";

	public static WebElement SubcribeBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='myInput text-ellipsis']"));
		Log.info("The subcribe button is found");
		return element;
	}

	public static void enter_AccountNo(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CheckoutPage.FreightCarrierAccountNo.xpath")),
				element, methodeName);
	}

	public static void enter_PhoneNo(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CheckoutPage.FreightCarrierPhoneNo.xpath")), element,
				methodeName);
	}

	public static void radioButton_ShippingMethod(String rdoOption) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CheckoutPage.FreightCarrierRadioButton"), 2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CheckoutPage.FreightCarrierRadioButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		Reporter.log("Selecting '" + rdoOption + "' radio button...");
		if (!rdoOption.equalsIgnoreCase("freightCarrier")) {
		CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CheckoutPage.StandardShipping.RadioButton")),
					methodeName);
		} else {
		CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CheckoutPage.FreightCarrierRadioButton")),
					methodeName);
		}
		// Reporter.log("'" + rdoOption + "' radio button Selected");
	}

	public static void Select_FreightCarrier(String elementListBox, String preElementItem, String postElementItem,
			String selectItem) throws Throwable {
		CommonMethods.select_ItemFromList(elementListBox, preElementItem, postElementItem, selectItem);
	}

	public static void click_PlaceOrderButton() {
		// *****************sandy changes for thread.sleep
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")), 50);
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")));
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")),
				methodeName);
	}

	public static void click_GetQuoteButton() throws ParseException, InterruptedException {
		// *****************sandy changes for thread.sleep
		Thread.sleep(5000);
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath")), 30);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath"), 30);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath")),
				methodeName);
	}

	// == Account Details start
	public static void click_PaymentDetailsEditLink() throws InterruptedException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		boolean isEditLinkExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.EditLink")));

		Thread.sleep(2000);

		System.out.println("isEditLinkExist=> " + isEditLinkExist + "xpath=> "
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.EditLink"));

		if (isEditLinkExist) {

			CommonMethods.clickElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.EditLink")),
					methodeName);
		}
	}

	public static void click_PaymentDetailsExistingCC() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.ExistingCC")),
				methodeName);
	}

	public static void click_PaymentDetailsAddNewCardLink() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		boolean isPaymentDetailsAddNewCardLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddNewCardLink"),
				1);

		if (isPaymentDetailsAddNewCardLinkExist) {
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddNewCardLink")));

			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By
					.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddNewCardLink")),
					methodeName);
		} else {
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddNewCardLinkAlone")));

			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddNewCardLinkAlone")),
					methodeName);
		}

	}

	public static void click_PaymentDetailsChangeCardLink() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.ChangeNewCardLink"), 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.ChangeNewCardLink")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.ChangeNewCardLink")),
				methodeName);

	}

	public static void click_AccountDetailsNextButton() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.NextButton")),
				methodeName);
	}

	public static void enter_MainCVC(String cvc) {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")), cvc,
				methodeName);

		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")),
				Keys.TAB, methodeName);
	}

	public static void enter_CreditCardNumber(String cardNumber) throws InterruptedException {
		// Thread.sleep(1000);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		//
		// CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber")),
		// "");
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber")), 5);
		getInstance().getDriver()
				.findElement(
						By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber")))
				.click();
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber")),
				cardNumber, methodeName);
	}

	public static void enter_CardHolderName(String cardHolderName) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCHolderName")),
				cardHolderName, methodeName);
	}

	public static void enter_CardMonth(String cardMonth) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCMonth")),
				cardMonth, methodeName);
	}

	public static void Select_CardMonth(String elementListBox, String preElementItem, String postElementItem,
			int selectItem) throws Throwable {
		CommonMethods.select_ItemFromList(elementListBox, preElementItem, postElementItem, selectItem);
	}

	public static void enter_CardYear(String cardYear) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYear")), cardYear,
				methodeName);
	}

	public static void Select_CardYear(String elementListBox, String preElementItem, String postElementItem,
			int selectItem) throws Throwable {
		CommonMethods.select_ItemFromList(elementListBox, preElementItem, postElementItem, selectItem);
	}

	public static void enter_CVC(String cvc) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Cvc");
		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 2);
		if (!isElementPresent) {
			strXpath = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CvcNew");
		}

		CommonMethods.enterText(getInstance().getDriver(), By.xpath(strXpath), cvc, methodeName);

		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(), By.xpath(strXpath), Keys.TAB, methodeName);

	}

	public static void checkBox_SameAsShipping() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.SameAsShippingAdd")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
	CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.SameAsShippingAdd")),
				methodeName);
	}

	public static void checkBox_SetAsDefaultPaymentMethod() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String checkBoxSetAsDefaultPaymentMethodxpath = "";
		try {
			if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + (PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.PaymentDetails.SetAsDefaultPaymentMethod")), 1)) {
				checkBoxSetAsDefaultPaymentMethodxpath = PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.SetAsDefaultPaymentMethod");
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(checkBoxSetAsDefaultPaymentMethodxpath));

			CommonMethods.selectCheckBoxElement(getInstance().getDriver(), By.xpath(checkBoxSetAsDefaultPaymentMethodxpath),
						methodeName);

			} else if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + (PropertyLoader
					.getInstance().getProperty("accountManagemantPage.Payments.SameAsDefaultPaymentMethod")), 1)) {
				checkBoxSetAsDefaultPaymentMethodxpath = PropertyLoader.getInstance()
						.getProperty("accountManagemantPage.Payments.SameAsDefaultPaymentMethod");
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

	public static void checkBox_SetAsDefaultPaymentMethod_N24() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String checkBoxSetAsDefaultPaymentMethodxpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.SetAsDefaultPaymentMethod");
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

	public static void checkBox_SetAsDefaultPaymentMethod_NS24(boolean flagSetAsDefaultPayMethod)
			throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strCheckedCheckboxXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.SetAsDefaultPaymentMethodChecked");
		String strCheckboxXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.SetAsDefaultPaymentMethod");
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

	public static void click_AddCardButton() throws ParseException, InterruptedException {
		int loopCount = 1;
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		// try {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCardButton"),
				5);
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCardButton")),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCardButton")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCardButton")),
				methodeName);
		boolean isAddCardButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCardButton"),
				2);

		while (isAddCardButtonPresent && loopCount <= 6) {

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
					.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCardButton")));
			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
					By.xpath(
							PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCardButton")),
					methodeName);

			isAddCardButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCardButton"), 2);
			loopCount++;
		}

		// } catch (ElementClickInterceptedException e) {
		// boolean isAddCardButtonPresent =
		// CommonMethods.waitTillElementIsVisible(driver, "xpath=="
		// +
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCardButton"),
		// 2);
		//
		// while (isAddCardButtonPresent && loopCount <= 6) {
		// Thread.sleep(1000);
		// try {
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
		// By.xpath(PropertyLoader
		// .getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCardButton")));
		//
		// CommonMethods
		// .clickElement(driver,
		// By.xpath(PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.AddCardButton")),
		// methodeName);
		// } catch (ElementClickInterceptedException e1) {
		// Thread.sleep(1000);
		// CommonMethods
		// .clickElementWithJavaScript(driver,
		// By.xpath(PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.AddCardButton")),
		// methodeName);
		// }
		//
		// isAddCardButtonPresent =
		// CommonMethods.waitTillElementIsVisible(driver, "xpath=="
		// +
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCardButton"),
		// 2);
		// loopCount++;
		// }
		// }

		// if (CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCardButton"),
		// 1)) {
		// CommonMethods.waitTillElementClickable(driver,
		// By.xpath(
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCardButton")),
		// 10);
		// CommonMethods.clickElementWithJavaScript(driver,
		// By.xpath(
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCardButton")),
		// methodeName);
		// }
	}

	public static void click_SaveChanges() throws ParseException, InterruptedException {
		int loopCount = 1;
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.EditOrChangeCC.SaveChangesButton"), 5);
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.EditOrChangeCC.SaveChangesButton")), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("CompleteOrderPage.PaymentDetails.EditOrChangeCC.SaveChangesButton")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.EditOrChangeCC.SaveChangesButton")),
				methodeName);
		boolean isAddCardButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.EditOrChangeCC.SaveChangesButton"),
				2);

		while (isAddCardButtonPresent && loopCount <= 6) {

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("CompleteOrderPage.PaymentDetails.EditOrChangeCC.SaveChangesButton")));
			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.EditOrChangeCC.SaveChangesButton")),
					methodeName);

			isAddCardButtonPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.EditOrChangeCC.SaveChangesButton"),
							2);
			loopCount++;
		}

	}

	public static void click_OpenCreditButton() throws Throwable {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.OpenCreditButton"),
				15);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.OpenCreditButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.OpenCreditButton")),
				methodeName);
	}

	public static void click_PaypalButton() throws Throwable {

		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PaypalButton")), 30);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PaypalButton")));
		// *************
		Thread.sleep(10000);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PaypalButton")), methodeName);
	}

	public static void click_PayWitPaypalButton() throws Throwable {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PaymentDetails.PayWithPaypalButton"), 15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PayWithPaypalButton")));

		// Thread.sleep(1000);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PayWithPaypalButton")), methodeName);

		// CommonMethods.ForciblyClickElement(getInstance().getDriver(),
		// CommonMethods.getElement(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PayWithPaypalButton")),
		// methodeName));

	}

	public static void enter_OpenCreditNumber(String strOpenCreditNo) throws InterruptedException, ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.OpenCreditNumberTextBox"),
				10);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.OpenCreditNumberTextBox")),
				strOpenCreditNo, methodeName);

		Thread.sleep(500);

		getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.OpenCreditNumberTextBox")))
				.sendKeys(Keys.TAB);

	}

	public static void click_AccountDetailsAddNewAddressLink() {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.AddNewAddressLink")),
				20);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		try {
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.AddNewAddressLink")));

			CommonMethods
					.clickElementWithJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.Address.AddNewAddressLink")),
							methodeName);

		} catch (Throwable e) {

			e.printStackTrace();
		}
	}

	public static void click_DefaultAddressPencileIcon() {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressPencilIcon")),
				20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressPencilIcon")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressPencilIcon")),
				methodeName);

	}

	public static void enter_FirstName(String element) throws ParseException {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName")),
				element, methodeName);
	}

	public static WebElement get_FirstName() throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"), 3);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName")),
				methodeName);
	}

	public static void enter_LastName(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.LastName")),
				element, methodeName);
	}

	public static void enter_PhoneNumber(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.PhoneNumber")),
						element, methodeName);
	}

	public static void enter_Extension(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.Extension")),
				element, methodeName);
	}

	public static void enter_CompanyName(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.CompanyName")),
						element, methodeName);
	}

	public static void enter_streetAddressLine1(String element) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.Address.streetAddressLine1"), 5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.streetAddressLine1")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.Address.streetAddressLine1")),
				"streetAddressLine1field");
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.Address.streetAddressLine1")),
				element, methodeName);

	}

	public static void enter_streetAddressLine1CA(String element) {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.streetAddressLine1Ca")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.Address.streetAddressLine1Ca")),
				element, methodeName);

	}

	public static void enter_streetAddressLine1Admin(String element) {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.streetAddressLine1Admin")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.Address.streetAddressLine1Admin")), "");
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.Address.streetAddressLine1Admin")),
				element, methodeName);

	}

	public static void enter_AddressLine2(String element) {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.AddressLin2")),
						element, methodeName);
	}

	public static void enter_AddressLine2CA(String element) {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.AddressLin2Ca")),
						element, methodeName);
	}

	public static void enter_AddressLin2Admin(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.Address.AddressLin2Admin")),
				element, methodeName);
	}

	public static void enter_Zipcode(String element) throws ParseException, InterruptedException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.Zipcode"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.Zipcode")));

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.Zipcode")));
		try {
			CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.Zipcode")),
					"Zipcodefield");

		} catch (ElementClickInterceptedException e) {
			Thread.sleep(500);
			CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.Zipcode")),
					"Zipcodefield");
		}
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.Zipcode")),
				element, methodeName);
	}

	public static void enter_ZipcodeAdmin(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.ZipcodeAdmin"), 5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.ZipcodeAdmin")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.ZipcodeAdmin")),
						element, methodeName);
	}

	public static void enter_AddressDesc(String element) {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.AddressDesc")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.AddressDesc")),
						element, methodeName);
	}

	public static void click_SetAsDefaultAddress() throws Throwable {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" +
		// PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.Address.SetAsDefaultAddress"),
		// 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.SetAsDefaultAddress")));

		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.SetAsDefaultAddress")),
						methodeName);
	}

	public static void checkBox_SetAsDefaultAddress_NS24(boolean flagSetAsDefaultAddress) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strCheckedCheckboxXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.Address.SetAsDefaultAddressChecked");
		String strCheckboxXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.Address.SetAsDefaultAddress");

		boolean isCheckboxchecked = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strCheckedCheckboxXpath, 1);

		if (isCheckboxchecked) {
			strCheckboxXpath = strCheckedCheckboxXpath;
		}
		try {
			if (flagSetAsDefaultAddress) {

				if (!isCheckboxchecked) {
					Reporter.log("Check -> 'Set as default address' Checkbox");
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strCheckboxXpath));
					CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strCheckboxXpath), methodeName);

				}
			} else {
				if (isCheckboxchecked) {
					Reporter.log("Uncheck -> 'Set as default address' Checkbox");
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strCheckboxXpath));
					CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strCheckboxXpath), methodeName);

				}
			}

		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static void checkBox_AddThisShippAddToMyList_NS24(boolean flagAddThisShippAddToMyList)
			throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strCheckedCheckboxXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.Address.AddThisShippingAddressToMyListChecked");
		String strCheckboxXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.Address.AddThisShippingAddressToMyList");

		boolean isCheckboxchecked = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strCheckedCheckboxXpath, 1);

		if (isCheckboxchecked) {
			strCheckboxXpath = strCheckedCheckboxXpath;
		}
		try {
			if (flagAddThisShippAddToMyList) {

				if (!isCheckboxchecked) {
					Reporter.log("Check -> 'Add this Shipping address to my list' Checkbox");
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strCheckboxXpath));
					CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strCheckboxXpath), methodeName);

				}
			} else {
				if (isCheckboxchecked) {
					Reporter.log("Uncheck -> 'Add this Shipping address to my list' Checkbox");
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strCheckboxXpath));
					CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strCheckboxXpath), methodeName);

				}
			}

		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static void click_AddaddressButton() throws Throwable {
		int loopCount = 0;
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		// try {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.AddaddressButton")),
				5);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.AddaddressButton")));

		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.AddaddressButton")),
						methodeName);

		boolean isAddAddressButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.AddaddressButton"),
				2);

		while (isAddAddressButtonPresent && loopCount <= 5) {
			Thread.sleep(500);
			CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.PaymentDetails.Address.AddaddressButton")), 5);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.AddaddressButton")));
			CommonMethods
					.clickElementWithJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.Address.AddaddressButton")),
							methodeName);

			isAddAddressButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.AddaddressButton"),
					2);

			loopCount++;
		}
		// } catch (ElementClickInterceptedException e) {
		// try {
		// CommonMethods.waitTillElementClickable(driver,
		// By.xpath(PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.Address.AddaddressButton")),
		// 5);
		//
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
		// By.xpath(PropertyLoader
		// .getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.AddaddressButton")));
		// CommonMethods.clickElement(driver,
		// By.xpath(PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.Address.AddaddressButton")),
		// methodeName);
		// } catch (ElementClickInterceptedException e1) {
		// boolean isAddAddressButtonPresent =
		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==" + PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.Address.AddaddressButton"),
		// 2);
		//
		// while (isAddAddressButtonPresent && loopCount <= 5) {
		// Thread.sleep(500);
		// CommonMethods
		// .waitTillElementClickable(driver,
		// By.xpath(PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.Address.AddaddressButton")),
		// 5);
		//
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
		// By.xpath(PropertyLoader
		// .getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.AddaddressButton")));
		// CommonMethods.clickElementWithJavaScript(driver,
		// By.xpath(PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.Address.AddaddressButton")),
		// methodeName);
		//
		// isAddAddressButtonPresent = CommonMethods
		// .waitTillElementIsVisible(driver,
		// "xpath==" + PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.Address.AddaddressButton"),
		// 2);
		//
		// loopCount++;
		// }
		// }
		//
		// }

	}

	public static void click_KeepThisAddressSingle() throws Throwable {
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.KeepThisAddressSingleButton"),
						2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.KeepThisAddressSingleButton")));

		Thread.sleep(500);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.Address.KeepThisAddressSingleButton")),
				methodeName);
	}

	public static void click_UseSuggestedAddress() throws Throwable {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.Address.UseSuggestedAddress"), 2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.UseSuggestedAddress")));

		Thread.sleep(500);

		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.UseSuggestedAddress")),
						methodeName);
	}

	public static void click_KeepThisAddress() throws Throwable {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.KeepThisAddress"),
				2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.KeepThisAddress")));

		Thread.sleep(500);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.KeepThisAddress")),
				methodeName);
	}

	public static void click_ChangeAddressLink() throws Throwable {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.ChangeAddressLink")),
				20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.ChangeAddressLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.ChangeAddressLink")),
						methodeName);
	}

	public static WebElement get_DefaultAddressHolderNm() throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("completeOrder.ShippingAddressHolderName"), 1);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("completeOrder.ShippingAddressHolderName")),
				methodeName);
	}

	public static WebElement get_ItemKey(String gridXpath, int i) throws ParseException, InterruptedException {
		Thread.sleep(2000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + gridXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.ItemKey"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(gridXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.ItemKey")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(gridXpath + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.ItemKey")),
				methodeName);
	}

	public static WebElement get_ItemQty(String gridXpath, int i) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + gridXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.ItemQty"), 20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(gridXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.ItemQty")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(gridXpath + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.ItemQty")),
				methodeName);
	}

	public static WebElement get_ItemQty() throws ParseException, InterruptedException {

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

		String strXpath = PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.SingleItemQty");

		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 1);
		if (!isElementPresent) {
			strXpath = PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.QtyTextField");
		}
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_ViewQuoteStatus() throws Throwable {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.ViewQuotestatusbuttonXpath")),
				methodeName);
	}

	public static WebElement get_ExpectedDeliveryMsg() throws ParseException, InterruptedException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		// sandy changes
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.ExpectedDeliveryMsgXapth"),
		// 30);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.ExpectedDeliveryMsgXapth"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ExpectedDeliveryMsgXapth")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ExpectedDeliveryMsgXapth")),
				methodeName);
	}

	public static void click_PayWithGlobalIndustrialLogo() throws Throwable {
		Thread.sleep(3000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PayWithGlobalIndustrialLogo"),
				2);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PayWithGlobalIndustrialLogo")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PayWithGlobalIndustrialLogo")),
				methodeName);
	}

	public static void click_PayWithGlobalIndustrialbutton() throws Throwable {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PayWithGlobalIndustrialButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PayWithGlobalIndustrialButton")),
				methodeName);

	}

	public static void enter_GicCardNumber(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PayWithGlobalIndustrial.CardNumber"), 2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PayWithGlobalIndustrial.CardNumber")));
		CommonMethods.enterText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PayWithGlobalIndustrial.CardNumber")),
						element, methodeName);
	}

	public static void enter_GicCvv(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PayWithGlobalIndustrial.CardCvv")),
				element, methodeName);
	}

	public static void click_GiccContinuebutton() throws Throwable {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PayWithGlobalIndustrial.ContinueButton")),
				methodeName);
	}

	public static WebElement get_GiccAuthenticationMsg() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"CompleteOrderPage.PayWithGlobalIndustrial.CcAuthenticationPage.CcAuthenticationMsg")),
				methodeName);
	}

	public static void click_GiccAuthenticationPageContinuebutton() throws Throwable {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PayWithGlobalIndustrial.CcAuthenticationPage.ContinueButton"),
				3);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PayWithGlobalIndustrial.CcAuthenticationPage.ContinueButton")),
				methodeName);
	}

	public static WebElement get_QuotePlacementPageReviewOrderItemName() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.ReviewOrder.ItemName")),
				methodeName);
	}

	public static WebElement get_QuotePlacementPageReviewOrderItemKey() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.ReviewOrder.ItemKey")),
				methodeName);
	}

	public static WebElement get_QuotePlacementPageReviewOrderItemQty() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.ReviewOrder.ItemQty")),
				methodeName);
	}

	public static WebElement get_QuotePlacementPageReviewOrderItemPrice() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.ReviewOrder.ItemPrice")),
				methodeName);
	}

	public static WebElement get_QuotePlacementPageReviewOrderEstimatedDeliveryMsg() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("QuotePlacementPage.ReviewOrder.ItemEstimatedDeliveryMsg")),
				methodeName);
	}

	public static WebElement get_QuotePlacementPageOrderSummeryItemTotal() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemTotal")),
				methodeName);
	}

	public static WebElement get_QuotePlacementPageOrderSummerySubtotal() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.SubTotal")),
				methodeName);
	}

	public static WebElement get_QuotePlacementPageQuoteSummeryItemDetails(int i) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsText")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsText")),
				methodeName);

	}

	public static WebElement get_QuotePlacementPageOrderSummeryShipping() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.Shipping")),
				methodeName);
	}

	public static WebElement get_QuotePlacementPageOrderSummeryTotalbfreTax() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.TotalBeforeTax"),
				30);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.TotalBeforeTax")),
				methodeName);
	}

	public static WebElement get_QuotePlacementPageOrderSummeryEstimatedTax() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.EstimatedTax")),
				methodeName);
	}

	public static WebElement get_QuotePlacementPageOrderSummeryTotal() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.Total")),
				methodeName);
	}

	public static WebElement get_QuotePlacementPageOrderSummeryYourSavings() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.YourSavings")),
				methodeName);
	}

	public static void click_TermsAndConditionsLink() throws Throwable {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.TermsAndConditionsLink")),
				methodeName);
	}

	public static void click_QuotePlacementPageSelectPlanLink() throws Throwable {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("QuotePlacementPage.ReviewOrder.WarrantyGrid.SelectPlan")),
				methodeName);
	}

	public static void click_QuotePlacementPageAddPlanLink() throws Throwable {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.ReviewOrder.WarrantyGrid.AddPlan")),
				methodeName);
	}

	public static void click_QuotePlacementPageRemovePlanLink() throws Throwable {
		Thread.sleep(1000);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("QuotePlacementPage.ReviewOrder.WarrantyGrid.RemovePlan")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("QuotePlacementPage.ReviewOrder.WarrantyGrid.RemovePlan")),
				methodeName);
	}

	public static WebElement get_QuotePlacementPageWarrantyField() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.Warranty")),
				methodeName);
	}

	public static void click_QuotePlacementPageViewCartLink() throws Throwable {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("QuotePlacementPage.ViewCartLink"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.ViewCartLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.ViewCartLink")), methodeName);
	}

	public static WebElement get_QuotePlacementPageAdditionalChgAmt(int i) throws ParseException {
		// *****************sandy changes for thread.sleep
		CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.AdditionalChargesAmt") + i + "]"),
				30);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.AdditionalChargesAmt") + i + "]"),
				methodeName);

	}

	public static WebElement get_QuotePlacementPageQuoteSummeryAdditionalChgAmt() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.AdditionalChargesAmt")),
				methodeName);
	}

	public static WebElement get_QuotePlacementPageQuoteSummeryAdditionalChgAmt(int i) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("QuotePlacementPage.QuoteSummery.AdditionalChargesList") + "[" + i + "]"),
				methodeName);
	}

	public static WebElement get_QuotePlacementPageQuoteSummeryAdditionalChgName(int i) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("QuotePlacementPage.QuoteSummery.AdditionalChargesList") + "[" + i + "]"),
				methodeName);
	}

	public static WebElement get_AdditionalChgAmt(int i) throws ParseException {
		// *****************sandy changes for thread.sleep
		CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"CompleteOrderPage.ShippingMethods.AdditionalCharges.AdditionalChargesAmt") + "[" + i + "]"),
				30);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"CompleteOrderPage.ShippingMethods.AdditionalCharges.AdditionalChargesAmt") + "[" + i + "]"),
				methodeName);

	}

	public static WebElement get_OrderSummeryAdditionalChgAmt() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.AdditionalChargesAmt")),
				methodeName);
	}

	public static WebElement get_OrderSummeryAdditionalChgAmt(int i) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.OrderSummery.AdditionalChargesList") + "[" + i + "]"),
						methodeName);
	}

	public static WebElement get_OrderSummeryAdditionalChgName(int i) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.OrderSummery.AdditionalChargesList") + "[" + i + "]"),
						methodeName);
	}

	public static WebElement get_OrderCnfPageOrderSummeryAdditionalChgAmt() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("OrderConformationPage.OrderSummery.AdditionalChargesAmt")));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("OrderConformationPage.OrderSummery.AdditionalChargesAmt")),
				methodeName);
	}

	public static WebElement get_OrderCnfPageOrderSummeryEstTaxAmt() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("OrderConformationPage.OrderSummery.EstimatedTaxAmt")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("OrderConformationPage.OrderSummery.EstimatedTaxAmt")),
				methodeName);
	}

	public static WebElement get_OrderCnfPageOrderSummerySubTotal() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummery.ItemSubtotal")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderSummery.ItemSubtotal")),
				methodeName);
	}

	public static WebElement get_OrderCnfPageOrderSummeryTotal() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("OrderConformationPage.OrderSummery.OverallTotalamt")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("OrderConformationPage.OrderSummery.OverallTotalamt")),
				methodeName);
	}

	public static WebElement get_OrderCnfPageOrderSummeryShippingAmt() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConformationPage.OrderSummery.ShippingAmt")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConformationPage.OrderSummery.ShippingAmt")),
				methodeName);
	}

	public static WebElement get_OrderSummerySubTotal() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.SubTotal"), 15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.SubTotal")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.SubTotal")),
				methodeName);
	}

	public static WebElement get_OrderSummeryItemTotal() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.ItemTotal"), 15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.ItemTotal")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.ItemTotal")),
				methodeName);
	}

	public static WebElement get_OrderSummeryTotal() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.TotalAmt")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.TotalAmt")),
				methodeName);
	}

	public static WebElement get_OrderSummeryShippingAmt() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.ShippingAmt")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.ShippingAmt")),
				methodeName);
	}

	public static WebElement get_OrderSummeryEstimatedTaxAmt() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.EstimatedTaxAmt")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.EstimatedTaxAmt")),
				methodeName);
	}

	public static void click_QuoteConformationPagePrintLink() throws Throwable {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.PrintLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.PrintLink")), methodeName);
	}

	public static void checkBox_SetCCForFutureUse() throws ParseException {
		if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"), 1)) {

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUse")));
			methodeName = CommonMethods
					.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(), "_", 1);
		CommonMethods.selectCheckBoxElement(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUse")),
					methodeName);
		}
	}

	public static void checkBox_SetCCForFutureUse_NS24(boolean flagSetCCForFutureUse) throws ParseException {
		try {
			String strCheckedCheckboxXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked");
			String strCheckboxXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUse");
			methodeName = CommonMethods
					.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(), "_", 1);

			boolean isCheckboxchecked = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strCheckedCheckboxXpath, 1);

			if (isCheckboxchecked) {
				strCheckboxXpath = strCheckedCheckboxXpath;
			}

			if (flagSetCCForFutureUse) {

				if (!isCheckboxchecked) {
					Reporter.log("Check -> 'Save CC For Future Use' Checkbox");
					System.out.println("Check -> 'Save CC For Future Use' Checkbox");
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strCheckboxXpath));
					CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strCheckboxXpath), methodeName);

				}
			} else {
				if (isCheckboxchecked) {
					Reporter.log("Uncheck -> 'Save CC For Future Use' Checkbox");
					System.out.println("Uncheck -> 'Save CC For Future Use' Checkbox");
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strCheckboxXpath));
					CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strCheckboxXpath), methodeName);

				}
			}
		} catch (Exception e) {
			System.out.println("Element not present");
		}

	}

	public static void click_AddCreditCardCloseButton() throws ParseException, InterruptedException {
		Thread.sleep(1000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCCClose"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCCClose")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AddCCClose")),
				methodeName);

	}

	public static void click_AddAdddressCrossIcon() throws ParseException, InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		Thread.sleep(1000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ShippingInfo.AddAddressCrossIcon"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ShippingInfo.AddAddressCrossIcon")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("CompleteOrderPage.ShippingInfo.AddAddressCrossIcon")),
				methodeName);

	}

	public static WebElement get_FrieghtCarrierName(String strxpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("CheckoutPage.FreightCarrierListBox.selectedFreightCarrierNamexpath")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strxpath + PropertyLoader.getInstance()
						.getProperty("CheckoutPage.FreightCarrierListBox.selectedFreightCarrierNamexpath")),
				methodeName);
	}

	public static WebElement get_FrieghtCarrierAccountNumber() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Completeorderpage.FreightCarrier.AccountNumber")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Completeorderpage.FreightCarrier.AccountNumber")),
				methodeName);
	}

	public static WebElement get_FrieghtCarrierPhoneNumext() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Completeorderpage.FreightCarrier.PhoneExt")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Completeorderpage.FreightCarrier.PhoneExt")),
				methodeName);
	}

	public static void click_DefaultAddressBinIcon() throws ParseException, InterruptedException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressBinIcon"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressBinIcon")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressBinIcon")),
				methodeName);

	}

	public static void click_DeleteAddressYes() throws ParseException {
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.ShippingInfo.DefaultAddress.DeleteAddress.YesButton"),
						10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("CompleteOrderPage.ShippingInfo.DefaultAddress.DeleteAddress.YesButton")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.ShippingInfo.DefaultAddress.DeleteAddress.YesButton")),
				methodeName);

	}

	public static void click_CCPencilIcon() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid.PencilIcon"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid.PencilIcon")));

		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid.PencilIcon")),
						methodeName);

	}

	public static void click_DefaultCCBinIcon() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid.BinIcon"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid.BinIcon")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid.BinIcon")),
				methodeName);

	}

	public static void click_DeleteCCYes() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.DefaultCC.DeleteCC.YesButton"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCC.DeleteCC.YesButton")));

		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.DefaultCC.DeleteCC.YesButton")),
						methodeName);

	}

	public static void enter_EditCCAddressLine1(String element) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.EditCard.streetAddressLine1"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("CompleteOrderPage.PaymentDetails.EditCard.streetAddressLine1")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.EditCard.streetAddressLine1")),
				element, methodeName);
	}

	public static void enter_EditCCAddressLine2(String element) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.EditCard.Address.AddressLin2"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("CompleteOrderPage.PaymentDetails.EditCard.Address.AddressLin2")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.EditCard.Address.AddressLin2")),
				element, methodeName);
	}

	public static void enter_PostalCodeorZipCode(String element) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.AddorEditCard.Address.PostalCodeOrZipCode"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.AddorEditCard.Address.PostalCodeOrZipCode")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.AddorEditCard.Address.PostalCodeOrZipCode")),
				element, methodeName);
	}
	// Retrive quotes page-> click any quote -> checkout button displayed that
	// button is below

	public static void click_QuoteDetailsPageCheckOutButton() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		try {
			// *****************sandy changes for thread.sleep
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			CommonMethods.waitTillElementClickable(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuoteDetailsPage.CheckOut.Button.Xpath")), 30);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuoteDetailsPage.CheckOut.Button.Xpath")));

			CommonMethods.clickElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuoteDetailsPage.CheckOut.Button.Xpath")),
					methodeName);
		} catch (Throwable e) {
			e.printStackTrace();
		}
	}

	public static WebElement get_QuoteDetailsPagePartialQuoteMsg() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Quoteretrivepage.PartialQuoteMsg"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Quoteretrivepage.PartialQuoteMsg")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Quoteretrivepage.PartialQuoteMsg")), methodeName);
	}

	public static WebElement get_QuoteDetailsPageSpecialQuoteMsg() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.SpecialQuoteMsg"),
				50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.SpecialQuoteMsg")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.SpecialQuoteMsg")),
				methodeName);
	}

	public static WebElement get_QuoteDetailsPageItemDetailsItemKey(String strXpath, int i) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strXpath + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("Quoteretrivepage.ItemDetails.ItemGrid.ItemKey"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("Quoteretrivepage.ItemDetails.ItemGrid.ItemKey")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("Quoteretrivepage.ItemDetails.ItemGrid.ItemKey")),
				methodeName);
	}

	public static WebElement get_ReviewOrderProductItemKey(String strXpath, int i) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemKey"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemKey")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemKey")),
				methodeName);
	}

	public static WebElement get_ReviewOrderProductName(String strXpath, int i) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemName"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemName")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemName")),
				methodeName);
	}

	public static WebElement get_DefaultCCHolderName() throws ParseException {
		// ** if in future change in xpath for ca or usa change here
		String strXpath = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid");
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strXpath
								+ PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid.CardHolderName"),
						10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + PropertyLoader
				.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid.CardHolderName")));

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(strXpath + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid.CardHolderName")),
						methodeName);
	}

	public static WebElement get_DefaultGridCCNumber() throws ParseException {
		// ** if in future change in xpath for ca or usa change here
		String strXpath = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid");
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath + PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid.CardHolderNumber"), 2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + PropertyLoader
				.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid.CardHolderNumber")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid.CardHolderNumber")),
				methodeName);
	}

	public static WebElement get_DefaultAddressHolderName(String strXpath) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strXpath
						+ PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressGrid.AddressHolderName"),
				10);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressGrid.AddressHolderName")),
				methodeName);
	}

	public static WebElement get_DefaultAddressZipcode(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressGrid.ZipCode"),
				10);

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(strXpath + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressGrid.ZipCode")),
						methodeName);
	}

	public static WebElement get_ChangeCCSectionCCHolderName(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.ChangeCC.CCGridList") + "["
				+ i + "]"
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.ChangeCC.CCHolderName"),
				10);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.ChangeCC.CCGridList")
								+ "[" + i + "]"
								+ PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.ChangeCC.CCHolderName")),
				methodeName);

	}

	public static WebElement get_OrderSummeryItemDetails(int i) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.ItemDetailsList")
						+ "[" + i + "]" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.YourOrderSummery.ItemDetailsText")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.ItemDetailsList")
								+ "[" + i + "]"
								+ PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.YourOrderSummery.ItemDetailsText")),
				methodeName);

	}

	public static void click_OrderSummeryTermsAndConditions() throws ParseException, InterruptedException {
		int loopcount = 1;
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.TermsAndConditionsLink"),
				50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.TermsAndConditionsLink")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.TermsAndConditionsLink")),
				methodeName);

		boolean isTermsAndConditionsLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.TermsAndConditionsLink"), 5);

		Set<String> windowList = getInstance().getDriver().getWindowHandles();
		int windowCount = windowList.size();
		while (isTermsAndConditionsLinkPresent && loopcount <= 5 && windowCount == 1) {

			CommonMethods
					.clickElementWithJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.OrderSummery.TermsAndConditionsLink")),
							methodeName);

			Thread.sleep(2000);
			isTermsAndConditionsLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.TermsAndConditionsLink"),
					5);
			windowList = getInstance().getDriver().getWindowHandles();
			windowCount = windowList.size();
			loopcount++;

		}

	}

	public static void click_HavePromocodeText() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.HavePromocodeText"), 50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.HavePromocodeText")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.HavePromocodeText")), methodeName);

	}

	public static void enter_PromocodeTf(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.EnterPromocodeTf"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.EnterPromocodeTf")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.EnterPromocodeTf")), element,
				methodeName);
	}

	public static void click_ApplyPromocode() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.ApplyPromocodeButton"), 50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ApplyPromocodeButton")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ApplyPromocodeButton")),
				methodeName);

	}

	public static void click_RemovePromocode() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.RemovePromocodeLink"), 50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.RemovePromocodeLink")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.RemovePromocodeLink")),
				methodeName);

	}

	public static WebElement get_PromocodeDiscountedAmt() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.PromocodediscountedAmmount"),
				50);

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.OrderSummery.PromocodediscountedAmmount")),
						methodeName);
	}

	public static WebElement get_ClearanceDiscountedAmt() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.ClearanceDiscountamt"),
				10);

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.ClearanceDiscountamt")),
				methodeName);
	}

	public static WebElement get_PromotionalDiscountedAmt() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.PromotionalDiscountamt"),
				10);

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.YourOrderSummery.PromotionalDiscountamt")),
						methodeName);
	}

	public static WebElement get_ContractualDiscountedAmt() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.ContractualDiscountamt"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.ContractualDiscountamt")));

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.YourOrderSummery.ContractualDiscountamt")),
						methodeName);
	}

	public static WebElement get_BulkQtyDiscountedAmt() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.BulkQtyDiscountamt"),
				10);

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.BulkQtyDiscountamt")),
				methodeName);
	}

	public static void click_WarrantyTile() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid"), 50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid")),
				methodeName);

	}

	public static void click_WarrantyRemoveLink() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.RemovePlan"),
				50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.RemovePlan")));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.RemovePlan")),
				methodeName);

	}

	public static void click_ReviewOrderAddWarrantyLink(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.PlanList") + "["
				+ i + "]"
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.AddPlan"), 50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.PlanList")
						+ "[" + i + "]" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.AddPlan")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.PlanList")
								+ "[" + i + "]"
								+ PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.AddPlan")),
				methodeName);

	}

	public static WebElement get_ReviewOrderSelectedWarrantyAmt(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.PlanList") + "["
				+ i + "]"
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.WarrantyAmount"),
				10);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.PlanList")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.WarrantyAmount")),
				methodeName);
	}

	public static void click_ReviewOrderRemoveLink(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.RemoveLink"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.RemoveLink")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.RemoveLink")),
				methodeName);

	}

	public static void click_ReviewOrderQtyListbox() throws Throwable {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.Qtylistbox"), 30);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.Qtylistbox")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.Qtylistbox")),
				methodeName);
	}

	public static WebElement get_OrderConfomPgFrieghtCarrierName() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("OrderConfirmationPage.ShippingMethodInfo.FreightCarrierName")));
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("OrderConfirmationPage.ShippingMethodInfo.FreightCarrierName")),
						methodeName);
	}

	public static WebElement get_OrderConfomPgFrieghtCarrierAccountNum() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("OrderConfirmationPage.ShippingMethodInfo.FreightCarrierAccountNum")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("OrderConfirmationPage.ShippingMethodInfo.FreightCarrierAccountNum")),
				methodeName);
	}

	public static WebElement get_OrderConfomPgFrieghtCarrierPhoneNum() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("OrderConfirmationPage.ShippingMethodInfo.FreightCarrierPhoneNum")));
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("OrderConfirmationPage.ShippingMethodInfo.FreightCarrierPhoneNum")),
						methodeName);
	}

	public static WebElement get_OrderConfomPgFrieghtCarrierPhoneNumExt() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("OrderConfirmationPage.ShippingMethodInfo.FreightCarrierPhoneNumExt")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("OrderConfirmationPage.ShippingMethodInfo.FreightCarrierPhoneNumExt")),
				methodeName);
	}

	public static WebElement get_StateRestrictedItemMsg(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.StateRestrictedMsg"),
				15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid")
						+ "[" + i + "]" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.ReviewOrder.StateRestrictedMsg")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.StateRestrictedMsg")),
				methodeName);
	}

	public static WebElement get_ReviewOrderProductAmt(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemPrice"),
				10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemPrice")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.ItemPrice")),
				methodeName);
	}

	public static void click_ChangeAddSaveChanges() throws Throwable {
		try {
			methodeName = CommonMethods
					.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(), "_", 1);

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ShippingInfo.ChangeAddress.SaveChangesButton"), 2);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("CompleteOrderPage.ShippingInfo.ChangeAddress.SaveChangesButton")));

			CommonMethods.clickElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.ShippingInfo.ChangeAddress.SaveChangesButton")),
					methodeName);
		} catch (Exception e) {
			System.out.println("Element not present");
		}
	}

	public static WebElement get_OrderSummeryDiscounts(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.DiscountsList")
						+ "[" + i + "]",
				10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.DiscountsList")));
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.YourOrderSummery.DiscountsList") + "[" + i + "]"),
						methodeName);
	}

	// public static void click_ContinueShopping() throws ParseException,
	// InterruptedException {
	//
	// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
	// "xpath==" +
	// PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ContinueShoppingButton"),
	// 10);
	// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
	// By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ContinueShoppingButton")));
	//
	// methodeName =
	// CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
	// "_", 1);
	//
	// CommonMethods.clickElement(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ContinueShoppingButton")),
	// methodeName);
	//
	// }

}
