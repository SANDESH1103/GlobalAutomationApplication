package com.systemax.selenium.page;

import java.text.ParseException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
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

public class LoginGecWebPage extends BaseClass {

	
	 Actions action = new Actions(getInstance().getDriver());
	//static WebDriverWait wait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(30));
	public static WebElement element;

	/** The methodeName. */
	private static String methodeName = "";

	public static void click_LoginMyAccountCommonButton() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='flexWrapper']/i", 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath("//*[@class='flexWrapper']/i"));

//		 CommonMethods.clickElement(getInstance().getDriver(),
//		 By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")),
//		 methodeName);

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath("//*[@class='flexWrapper']/i"), methodeName);

	}

	public static void hover_LoginMyAccountCommonButton() throws ParseException, InterruptedException {

		// CommonMethods.handleFeedBackSurveyPopup_New();

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));

		CommonMethods.hoverElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")),
				methodeName);
	}

	public static void click_PopupLoginButton() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.Login.popup.login.button")), methodeName);
	}

	public static void click_LoginMyAccountQuoteButton() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.quoteLink")),
				methodeName);
	}

	public static void click_PopupCreateAccountButton() {
		String popUpbuttonxpath = "";
		// if (!ConstantMain.Is_CA_Locale) {
		popUpbuttonxpath = PropertyLoader.getInstance().getProperty("account.createAccount.createAccount");
		// } else {
		// popUpbuttonxpath =
		// PropertyLoader.getInstance().getProperty("account.createAccount.createAccountCa");
		// }
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(popUpbuttonxpath), methodeName);

	}

	public static void enter_LoginUserName(String userName) throws ParseException, InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("account.login.loginusername"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.loginusername")));
		Thread.sleep(500);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.loginusername")), "");
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.loginusername")), userName,
				methodeName);

	}

	public static void enter_LoginPassword(String passwrod) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("account.login.loginpassword"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.loginpassword")));
		Reporter.log("Enter password --> ***********");
		getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance().getProperty("account.login.loginpassword")))
				.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance().getProperty("account.login.loginpassword")))
				.sendKeys(passwrod);

		// CommonMethods.enterText(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("account.login.loginpassword")),
		// passwrod,
		// methodeName);
	}

	public static void click_LoginSubmitButton() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.loggedin.EmailRadioBtn")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		String strURL = getInstance().getDriver().getCurrentUrl();

		if (!ConstantMain.Is_CA_Locale) {

			if (strURL.contains("account")) {
				Reporter.log("Login At Login Scenario...");

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("account.Login.popup.login.submit.button")));

				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("account.Login.popup.login.submit.button")),
						methodeName);

			} else {
				Reporter.log("Login At Checkout Scenario...");

				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(
								PropertyLoader.getInstance().getProperty("account.Login.Returning.User.submit.button")),
						methodeName);
			}
		} else {
			// Reporter.log("Login At Login Scenario...");
			//
			// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
			// By.xpath(PropertyLoader.getInstance().getProperty("account.Login.popup.login.submit.buttonCa")));
			//
			// CommonMethods.clickElement(driver,
			// By.xpath(PropertyLoader.getInstance().getProperty("account.Login.popup.login.submit.buttonCa")),
			// methodeName);

			if (strURL.contains("account")) {
				Reporter.log("Login At Login Scenario...");

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("account.Login.popup.login.submit.button")));

				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("account.Login.popup.login.submit.button")),
						methodeName);

			} else {
				Reporter.log("Login At Checkout Scenario...");

				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(
								PropertyLoader.getInstance().getProperty("account.Login.Returning.User.submit.button")),
						methodeName);
			}

		}
	}

	public static void click_SignoutButton() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("account.Myaccount.SignOutButton"), 2);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.Myaccount.SignOutButton")), methodeName);

	}

	public static WebElement get_SignoutButton() throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("account.Myaccount.SignOutButton"), 2);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.Myaccount.SignOutButton")), methodeName);
	}

	public static void enter_PasswordFreeLoginEmailidOrUserid(String strEmailIdorUserId) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PasswordFreeLogin.EmailIdTextField"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.EmailIdTextField")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.EmailIdTextField")),
				strEmailIdorUserId, methodeName);
	}

	public static void click_PasswordFreeLoginSendLinkButton() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SendLinkButton"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SendLinkButton")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SendLinkButton")), methodeName);

	}

	public static WebElement get_EmailConformationMsg() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PasswordFreeLogin.MailSendConformationMsg"), 30);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.MailSendConformationMsg")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.MailSendConformationMsg")),
				methodeName);

	}

	public static WebElement get_Emailmessage() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PasswordFreeLogin.MailSendMsg"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.MailSendMsg")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.MailSendMsg")), methodeName);

	}

	public static WebElement get_Validationmessage(String strValidationMsgXpath) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strValidationMsgXpath, 30);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strValidationMsgXpath));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strValidationMsgXpath), methodeName);

	}

	public static WebElement get_ForgetPasswordEmailHeader() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Forgotyourpassword_ResetPasswrod_Heading_Text"),
				20);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Forgotyourpassword_ResetPasswrod_Heading_Text")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Forgotyourpassword_ResetPasswrod_Heading_Text")),
				methodeName);

	}

	public static void enter_PhoneNumber(String phoneNumber) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.PhoneNumberTextField"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.PhoneNumberTextField")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.PhoneNumberTextField")),
				phoneNumber, methodeName);
	}

	public static void click_SendCode() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.SendCodeButton"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.SendCodeButton")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.SendCodeButton")),
				methodeName);

	}

	public static void enter_EnterOtpTextField(String phoneNumber) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.EnterOTPTextField"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.EnterOTPTextField")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.EnterOTPTextField")),
				phoneNumber, methodeName);
	}

	public static void click_VerifyOtp() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.VerifyOTPButton"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.VerifyOTPButton")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.VerifyOTPButton")),
				methodeName);

	}

	public static WebElement get_OTPSentConformationMsg() throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.OtpSendConformationMsg"),
				70);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.OtpSendConformationMsg")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.OtpSendConformationMsg")),
				methodeName);

	}

	public static WebElement get_OtpSendmessage() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.OtpSendMsg"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.OtpSendMsg")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.OtpSendMsg")), methodeName);

	}

	public static void click_RefreshPage() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("TempPhoneNumber.RefreshPageButtonTemp"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("TempPhoneNumber.RefreshPageButtonTemp")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("TempPhoneNumber.RefreshPageButtonTemp")),
				methodeName);

	}

	public static WebElement get_SmsText(int i) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("TempPhoneNumber.SmsList") + "[" + i + "]", 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("TempPhoneNumber.SmsList") + "[" + i + "]"));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("TempPhoneNumber.SmsList") + "[" + i + "]"),
				methodeName);

	}

	public static WebElement get_SmsTextTemp(int i) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("TempPhoneNumber.SmsListTemp") + "[" + i + "]",
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("TempPhoneNumber.SmsListTemp") + "[" + i + "]"));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("TempPhoneNumber.SmsListTemp") + "[" + i + "]"),
				methodeName);

	}

	public static WebElement get_SmsTime(int i) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("TempPhoneNumber.Sms.Time") + i + "]", 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("TempPhoneNumber.Sms.Time") + i + "]"));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("TempPhoneNumber.Sms.Time") + i + "]"), methodeName);

	}

	public static void click_EmailLinkTo() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ForgotPassword.EmailSendLink"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.EmailSendLink")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.EmailSendLink")), methodeName);

	}

	public static void click_BackToSignIn() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ForgotPassword.BackToSignInLink"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.BackToSignInLink")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.BackToSignInLink")), methodeName);

	}

	public static WebElement get_ResetPasswordSectionHeader() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.SectionHeader"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.SectionHeader")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.SectionHeader")),
				methodeName);

	}

	public static WebElement get_PasswordNotMeetReqMsg() throws ParseException {
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("ForgotPassword.ResetPassword.PasswordNotMeetRequirementValidationMsg"),
						10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("ForgotPassword.ResetPassword.PasswordNotMeetRequirementValidationMsg")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("ForgotPassword.ResetPassword.PasswordNotMeetRequirementValidationMsg")),
				methodeName);

	}

	public static WebElement get_PasswordNotMatchMsg() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("ForgotPassword.ResetPassword.PasswordNotMatchValidationMsg"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("ForgotPassword.ResetPassword.PasswordNotMatchValidationMsg")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ForgotPassword.ResetPassword.PasswordNotMatchValidationMsg")),
						methodeName);

	}

	public static void enter_NewPassword(String strPassword) throws Throwable {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.EnterPassword"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.EnterPassword")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.EnterPassword")),
				strPassword, methodeName);
		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ReEnterPassword")),
				Keys.TAB, "");

	}

	public static void enter_ReEnterNewPassword(String strPassword) throws Throwable {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ReEnterPassword"),
				10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ReEnterPassword")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ReEnterPassword")),
				strPassword, methodeName);
		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ReEnterPassword.ShowButton")),
				Keys.TAB, "");

	}

	public static void click_ResetPassword() throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ResetPasswordButton"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ResetPasswordButton")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ResetPasswordButton")),
				methodeName);

	}

	public static void enter_EmailIdTextField(String strEmailId, String strXpath) throws Throwable {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 30);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(), By.xpath(strXpath), strEmailId, methodeName);

	}

	public static void click_SendLink() throws ParseException {
		String strXpath = PropertyLoader.getInstance().getProperty("ForgotPassword.SendLinkButton");
		if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Checkout.ForgotPassword.SendLinkButton"), 2)) {
			strXpath = PropertyLoader.getInstance().getProperty("Checkout.ForgotPassword.SendLinkButton");
		}

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static void click_SMSCodeTo() throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ForgotPassword.SMSCodeLink"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.SMSCodeLink")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.SMSCodeLink")), methodeName);

	}

	public static void enter_EnterCodeTextField(String strEmailId) throws Throwable {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.EnterCodeTextField"),
				30);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.EnterCodeTextField")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.EnterCodeTextField")),
				strEmailId, methodeName);

	}

	public static void click_ContinueButton() throws ParseException {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ContinueButton")), 10);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ContinueButton"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ContinueButton")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ContinueButton")),
				methodeName);

	}

	// public static void click_Register() throws ParseException {
	// methodeName =
	// CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
	// "_", 1);
	//
	// CommonMethods.waitTillElementIsVisible(driver,
	// "xpath==" +
	// PropertyLoader.getInstance().getProperty("account.RegisterButton"), 10);
	//
	// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("account.RegisterButton")));
	//
	// CommonMethods.clickElement(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("account.RegisterButton")),
	// methodeName);
	//
	// }

}
