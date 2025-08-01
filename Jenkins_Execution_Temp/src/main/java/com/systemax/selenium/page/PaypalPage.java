package com.systemax.selenium.page;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import org.testng.Reporter;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

import freemarker.core.ParseException;

public class PaypalPage extends BaseClass{
	
  Actions action = new Actions(getInstance().getDriver());
	//static WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	public static WebElement  element;

	/** The methodeName. */
	private static String methodeName = "";

	public static void enter_EmailIDOrMobileNo(String strTexttoEnter) throws java.text.ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.EmailIdTextBox"), 15);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.EmailIdTextBox")),
				strTexttoEnter, methodeName);
	}

	public static void click_EmailIdNextButton() throws Throwable {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.EmailIdNextButton")),
				methodeName);
	}
	public static void click_UsePasswordInsteadButton() throws Throwable {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.PasswordTextBox"), 15);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.UsePasswordInstead")),
				methodeName);
	}

	public static void click_PaypalClickTContinueLink() throws Throwable {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.PaypalClickTContinueLink")),
				methodeName);
	}

	public static void enter_Password(String strTexttoEnter)
			throws ParseException, java.text.ParseException, InterruptedException {
		Thread.sleep(1000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.PasswordTextBox"), 2);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.PasswordTextBox")),
				strTexttoEnter, methodeName);
	}

	public static void click_PaypalLoginButton() throws Throwable {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.PaypalLoginButton"), 3);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.PaypalLoginButton")),
				methodeName);
	}
	
	public static void click_PayButton() throws Throwable {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.PaypalLoginButton"), 3);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.PayBtn")),
				methodeName);
	}

	public static void radioButton_PayWith(String rdoOption) throws Throwable {

		boolean istRadioButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.PaypalPaySelectedRadioButton"),
				1);

		System.out.println("istRadioButtonExist => " + istRadioButtonExist);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.PaypalPaySelectedRadioButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		Reporter.log("Selecting  '" + rdoOption + "' button...");

		if (rdoOption.equalsIgnoreCase("FirstRadioButton")) {

		CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("PaymentDetails.PayPalPage.PaypalPaySelectedRadioButton")),
							methodeName);

		} else if (rdoOption.equalsIgnoreCase("PaypalPayIn4")) {

		CommonMethods.selectCheckBoxElement(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.PaypalPayIn4RadioButton")),
					methodeName);
			// do something
			click_billingInfoContinueButton();
			// String strBillingAddress = get_BillingAddressText().getText();
			click_AgreeAndApplyButton();

		} else {
		CommonMethods.selectCheckBoxElement(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.PaypalCreditRadioButton")),
					methodeName);

		}
		Reporter.log("'" + rdoOption + "' Radio button Selected");

	}

	public static void click_ContinuetoApplicationButton() throws Throwable {
		try {
		Thread.sleep(100);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.ContinuetoApplication"),
				2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.ContinuetoApplication")));

		Thread.sleep(500);
	

		// CommonMethods.userSpecifiedScreenshot(driver,
		// "InSIdeContineButtonPAYPAL_Start");

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.ContinuetoApplication")),
				methodeName);
		}catch(Exception e){
			System.out.println("Continue to application screen not present");
		}

	}

	public static void click_billingInfoContinueButton() throws Throwable {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.billingInfoContinueButton")));

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.billingInfoContinueButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.billingInfoContinueButton")),
				methodeName);
	}

	public static WebElement  get_BillingAddressText() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.BillingAddressText")),
				methodeName);
	}

	public static void click_AgreeAndApplyButton() throws Throwable {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.AgreeAndApplyButton")),
				methodeName);
	}

}
