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
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class CreateNewUserAccountPage extends BaseClass {
	
	 Actions action = new Actions(getInstance().getDriver());
	 WebDriverWait webDriverWait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(30));
	public WebElement element;

	/** The methodeName. */
	private static String methodeName = "";

	public WebElement SubcribeBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='myInput text-ellipsis']"));
		Log.info("The subcribe button is found");
		return element;
	}

	public static void click_on_login_link() {
		// Click on log in link on home page
		// @Given("^I have clicked the Login link")
		Reporter.log(PropertyLoader.getInstance().getProperty("account.clickLogInLink"));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")),
				methodeName);
	}

	public static void click_on_CreateAccount_link() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		// click_on_CreateAccount_link on home page
		Reporter.log(PropertyLoader.getInstance().getProperty("CommonMethodsFunctional.createAccount"));

		getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.createAccount")))
				.click();
	}
	// New Functionality 2022 End

	public static WebElement get_ElementName(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void enter_PhoneNumber(String phoneNumber) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.phoneNumber")), phoneNumber,
				methodeName);
	}

	public static void enter_CompanyName(String companyName) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("account.createAccount.companyName"), 2);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.companyName")), companyName,
				methodeName);
	}

	public static void enter_Extension(String extension) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.extension")), extension,
				methodeName);
	}

	public static void enter_Streetline(String street_line) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.street_line")), street_line,
				methodeName);
	}

	public static void enter_Secondary(String secondary) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.secondary")), secondary,
				methodeName);
	}

	public static void enter_Zipcode(String zipcode) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.zipcode")), zipcode,
				methodeName);
	}

	public static void enter_City(String city) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.city")), city, methodeName);
	}

	public static void enter_State(String state) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.state")), state, methodeName);
	}

	public static void checkBox_SameAsShipping() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.flagSameAsShipping")),
				methodeName);
	}

	public static void checkBox_NeedSalesRep() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.needSalesRep")), methodeName);
	}

	public static void checkBox_ConsumerBillingAddressRadio(String rdoOption) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		Reporter.log("Selecting '" + rdoOption + "' button...");
		if (rdoOption.equalsIgnoreCase("Home")) {
			CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.homeRadioButton")),
					methodeName);
		} else {
			CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.workRadioButton")),
					methodeName);
		}
		Reporter.log("'" + rdoOption + "' button Selected");
	}

	public static void click_CompleteRegistrationButton() {

		String completeRegistrationButton = "";
		// if (!ConstantMain.Is_CA_Locale) {
		completeRegistrationButton = PropertyLoader.getInstance()
				.getProperty("account.createAccount.completeRegistrationButton");
		// } else {
		// completeRegistrationButton = PropertyLoader.getInstance()
		// .getProperty("account.createAccount.completeRegistrationButtonCa");
		// }

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(completeRegistrationButton), methodeName);

	}

	public static void enter_FirstName(String firstName) {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		System.out.println("methodeName=> " + methodeName);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.firstNameEntered")), firstName,
				methodeName);
	}

	public static void enter_LastName(String lastName) {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.lastNameEntered")), lastName,
				methodeName);

	}

	public static void enter_EmailID(String emailID) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.emailAddressEntered")),
				emailID, methodeName);
	}

	public static void enter_Password(String password) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.passwordEntered")), password,
				methodeName);
	}

	public static void enter_confirmedPassword(String password) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.passwordConfirmationEntered")),
				password, methodeName);
	}

	public static void click_ProceedButton() throws Throwable {

		String proceedbuttonxpath = "";
		// if (!ConstantMain.Is_CA_Locale) {
		proceedbuttonxpath = PropertyLoader.getInstance().getProperty("account.createAccount.proceedSubmitButton");
		// } else {
		// proceedbuttonxpath = PropertyLoader.getInstance()
		// .getProperty("account.createAccount.proceedSubmitButtonCa");
		// }
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + proceedbuttonxpath, 3);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(proceedbuttonxpath), methodeName);
	}

}
